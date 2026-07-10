package com.company.sgtcbceao.jobs;

import com.company.sgtcbceao.entity.*;
import com.company.sgtcbceao.payload.PayloadBaobab;
import com.company.sgtcbceao.payload.PayloadFortuna;
import com.company.sgtcbceao.payload.PayloadIroco;
import io.jmix.core.DataManager;
import io.jmix.core.security.CurrentAuthentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigInteger;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;

@Service
public class WebhookDeliveryService {

    private static final Logger log = LoggerFactory.getLogger(WebhookDeliveryService.class);

    private static final int MAX_TENTATIVES = 3;
    // Délais avant relance, conformes au diagramme : 1min, 5min, 15min
    private static final long[] DELAIS_RELANCE_MS = {60_000L, 300_000L, 900_000L};
    // Header dédié pour la clé d'API SCGTC, propre à chaque application abonnée
    private static final String HEADER_API_KEY = "X-SCGTC-Api-Key";

    @Autowired
    private DataManager dataManager;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private TaskScheduler taskScheduler;

    @Autowired
    private WebhookAlertService webhookAlertService;

    @Autowired
    private CurrentAuthentication currentAuthentication;

    /**
     * Point d'entrée : appelé dès que le taux passe au statut Publié.
     */
    public void publierEtDistribuer(ExchangeRate taux) {
        List<Subscriber> abonnes = dataManager.load(Subscriber.class)
                .query("select s from Subscriber s where s.subscriberStatus = :statut")
                .parameter("statut", "ACTIF")
                .list();

        if (abonnes.isEmpty()) {
            log.warn("Aucun abonné actif trouvé dans WEBHOOK_ABONNES");
            return;
        }

        for (Subscriber abonne : abonnes) {
            envoyerAvecRelance(taux, abonne, 1);
        }
    }

    private void envoyerAvecRelance(ExchangeRate taux, Subscriber abonne, int tentative) {
        Long codeReponse = null;
        boolean succes = false;

        try {
            dataManager.saveWithoutReload(creerPayloadPourAbonne(abonne, taux));

            ExchangeRate verif = dataManager.load(ExchangeRate.class)
                    .id(taux.getId())
                    .optional()
                    .orElse(null);

            if (verif != null) {
                codeReponse = 200L;
                succes = true;
            } else {
                log.error("La sauvegarde semble avoir échoué silencieusement pour le taux {}", taux.getId());
            }

        } catch (Exception e) {
            log.error("Erreur envoi webhook vers {} (tentative {}/{}) : {}",
                    abonne.getApplicationName(), tentative, MAX_TENTATIVES, e.getMessage(), e);
        }

        if (succes) {
            taux.setAvailableDate(LocalDateTime.now());
            taux.setValidatedBy(currentAuthentication.getUser().getUsername());

            log.info("Taux validé par " + taux.getValidatedBy()
                    + " le " + taux.getAvailableDate());
            enregistrerJournal(taux, abonne, WebhookDeliveryStatus.LIVRE, codeReponse, BigInteger.valueOf(tentative));
            log.info("Livraison réussie vers {} (tentative {})", abonne.getApplicationName(), tentative);
            return;
        }

        if (tentative < MAX_TENTATIVES) {
            enregistrerJournal(taux, abonne, WebhookDeliveryStatus.EN_ATTENTE, codeReponse, BigInteger.valueOf(tentative));

            long delai = DELAIS_RELANCE_MS[tentative - 1];
            log.warn("Échec tentative {}/{} vers {}, relance dans {} ms",
                    tentative, MAX_TENTATIVES, abonne.getApplicationName(), delai);

            taskScheduler.schedule(
                    () -> envoyerAvecRelance(taux, abonne, tentative + 1),
                    new Date(System.currentTimeMillis() + delai)
            );
        } else {
            SubscriberJournal journal = enregistrerJournal(
                    taux, abonne, WebhookDeliveryStatus.ECHEC_TOTAL, codeReponse, BigInteger.valueOf(tentative));

            log.error("Échec définitif après {} tentatives vers {}", MAX_TENTATIVES, abonne.getApplicationName());

            webhookAlertService.envoyerAlerteEchecDefinitif(taux, abonne, journal);
        }
    }

    private SubscriberJournal enregistrerJournal(ExchangeRate taux, Subscriber abonne,
                                              WebhookDeliveryStatus statut, Long codeReponse, BigInteger tentative) {
        SubscriberJournal journal = dataManager.create(SubscriberJournal.class);
        journal.setExchangeRate(taux);
        journal.setSubscriber(abonne);
        journal.setTimeSent(OffsetDateTime.now());
        journal.setCreatedDate(OffsetDateTime.now());
        journal.setWebhookStatus(String.valueOf(statut));
        journal.setHttpCode(codeReponse);
        journal.setAttempts(tentative);
        return dataManager.save(journal);
    }

    private void construirePayloadFortuna(PayloadFortuna payload, ExchangeRate taux) {
        payload.setId(genererProchainIdFortuna());
        payload.setCurrency(taux.getCurrency());
        payload.setValueDate(taux.getValueDate());
        payload.setBuyRate(taux.getBuyRate());
        payload.setSellRate(taux.getSellRate());
        payload.setTransferBuyRate(taux.getTransferBuyRate());
        payload.setTransferSellRate(taux.getTransferSellRate());
        payload.setFixingRate(taux.getFixingRate());
    }

    private void construirePayloadIroco(PayloadIroco payload, ExchangeRate taux) {
        payload.setDaTauxCh(String.valueOf(taux.getValueDate()));
        payload.setFromCurrency(taux.getCurrency());
        payload.setToCurrency(String.valueOf(taux.getInverseRate()));
        payload.setRateSourceCode(taux.getReferenceCurrency());
    }

    private void construirePayloadBaobab(PayloadBaobab payload, ExchangeRate taux) {
        payload.setCurrency(taux.getCurrency());
        payload.setReferenceCurrency(taux.getReferenceCurrency());
        payload.setValueDate(taux.getValueDate());
        payload.setBuyRate(taux.getBuyRate());
        payload.setSellRate(taux.getSellRate());
        payload.setTransferBuyRate(taux.getTransferBuyRate());
        payload.setTransferSellRate(taux.getTransferSellRate());
        payload.setFixingRate(taux.getFixingRate());
        payload.setInverseRate(taux.getInverseRate());
    }
    private final Object VERROU_ID_FORTUNA = new Object();
    private Object creerPayloadPourAbonne(Subscriber abonne, ExchangeRate taux) {
        String nomAbonne = abonne.getApplicationName();

        switch (nomAbonne) {
            case "FORTUNA":
                PayloadFortuna pf = dataManager.create(PayloadFortuna.class);
                construirePayloadFortuna(pf, taux);
                return pf;
            case "IROCO":
                PayloadIroco pi = dataManager.create(PayloadIroco.class);
                construirePayloadIroco(pi, taux);
                return pi;
            case "BAOBAB":
                PayloadBaobab pb = dataManager.create(PayloadBaobab.class);
                construirePayloadBaobab(pb, taux);
                return pb;
            default:
                throw new IllegalStateException("Store non géré pour l'abonné : " + nomAbonne);
        }
    }

    @Autowired
    private Environment env;

    private Long genererProchainIdFortuna() {
        String url = env.getProperty("fortuna.datasource.url");
        String username = env.getProperty("fortuna.datasource.username");
        String password = env.getProperty("fortuna.datasource.password");

        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("select nextval('frt_taux_change_seq')")) {

            if (rs.next()) {
                return rs.getLong(1);
            }
            throw new IllegalStateException("Impossible de générer l'id Fortuna : aucune valeur retournée");

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la génération de l'id Fortuna", e);
        }
    }
}