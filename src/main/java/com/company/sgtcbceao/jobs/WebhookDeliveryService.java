package com.company.sgtcbceao.jobs;

import com.company.sgtcbceao.entity.*;
import com.company.sgtcbceao.payload.PayloadBaobab;
import com.company.sgtcbceao.payload.PayloadFortuna;
import com.company.sgtcbceao.payload.PayloadIroco;
import io.jmix.core.DataManager;

import io.jmix.core.security.SystemAuthenticator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.*;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;

@Service
public class WebhookDeliveryService {

    private static final Logger log = LoggerFactory.getLogger(WebhookDeliveryService.class);

    private static final int MAX_TENTATIVES = 3;
    // Délais avant relance, conformes au diagramme : 1min, 2min, 3min
    private static final long[] DELAIS_RELANCE_MS = {60_000L, 120_000L, 180_000L};

    @Autowired
    private DataManager dataManager;

    @Autowired
    private TaskScheduler taskScheduler;

    @Autowired
    private WebhookAlertService webhookAlertService;

    @Autowired
    private SystemAuthenticator systemAuthenticator;

    /**
     * Point d'entrée : appelé dès que le taux passe au statut Publié.
     */
    public void publierEtDistribuer(SaisieTaux taux) {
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

    public void publierEtDistribuerPourUnAbonne(SubscriberJournal journal) {
        envoyerAvecRelancePourUnAbonne(journal, 1);
    }

    private void envoyerAvecRelance(SaisieTaux taux, Subscriber abonne, int tentative) {
        systemAuthenticator.begin();
        try {

            Long codeReponse = null;
            boolean succes = false;

            try {
                dataManager.saveWithoutReload(creerPayloadPourAbonne(abonne, taux));

                SaisieTaux verif = dataManager.load(SaisieTaux.class)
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
                enregistrerJournal(taux, abonne, WebhookDeliveryStatus.EN_ATTENTE, 500L, BigInteger.valueOf(tentative));
                log.error("Erreur envoi webhook vers {} (tentative {}/{}) : {}",
                        abonne.getApplicationName(), tentative, MAX_TENTATIVES, e.getMessage(), e);
            }

            if (succes) {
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
                log.info("MAILLING");
            }
        } finally {
            systemAuthenticator.end();
        }
    }

    private void envoyerAvecRelancePourUnAbonne(SubscriberJournal journal, int tentative) {
        systemAuthenticator.begin();
        try {

            Long codeReponse = null;
            boolean succes = false;

            try {
                dataManager.saveWithoutReload(creerPayloadPourAbonne(journal.getSubscriber(), journal.getSaisieTaux()));

                SaisieTaux verif = dataManager.load(SaisieTaux.class)
                        .id(journal.getSaisieTaux().getId())
                        .optional()
                        .orElse(null);

                if (verif != null) {
                    codeReponse = 200L;
                    succes = true;
                } else {
                    log.error("La sauvegarde semble avoir échoué silencieusement pour le taux {}", journal.getSaisieTaux().getId());
                }

            } catch (Exception e) {
                updateJournal(journal, WebhookDeliveryStatus.EN_ATTENTE, 500L, BigInteger.valueOf(tentative));
                log.error("Erreur envoi webhook vers {} (tentative {}/{}) : {}",
                        journal.getSubscriber().getApplicationName(), tentative, MAX_TENTATIVES, e.getMessage(), e);
            }

            if (succes) {
                updateJournal(journal, WebhookDeliveryStatus.LIVRE, 500L, BigInteger.valueOf(tentative));
                log.info("Livraison réussie vers {} (tentative {})", journal.getSubscriber().getApplicationName(),tentative);
                return;
            }

            if (tentative < MAX_TENTATIVES) {
                updateJournal(journal, WebhookDeliveryStatus.EN_ATTENTE, 500L, BigInteger.valueOf(tentative));

                long delai = DELAIS_RELANCE_MS[tentative - 1];
                log.warn("Échec tentative {}/{} vers {}, relance dans {} ms",
                        tentative, MAX_TENTATIVES, journal.getSubscriber().getApplicationName(), delai);

                taskScheduler.schedule(
                        () -> envoyerAvecRelance(journal.getSaisieTaux(), journal.getSubscriber(), tentative + 1),
                        new Date(System.currentTimeMillis() + delai)
                );
            } else {
                SubscriberJournal journalUpdated = updateJournal(journal, WebhookDeliveryStatus.ECHEC_TOTAL, 500L, BigInteger.valueOf(tentative));

                log.error("Échec définitif après {} tentatives vers {}", MAX_TENTATIVES, journalUpdated.getSubscriber().getApplicationName());
                log.info("MAILLING");
                //webhookAlertService.envoyerAlerteEchecDefinitif(journalUpdated.getSaisieTaux(), journalUpdated.getSubscriber(), journalUpdated);
            }
        } finally {
            systemAuthenticator.end();
        }
    }

    private SubscriberJournal enregistrerJournal(SaisieTaux taux, Subscriber abonne,
                                                 WebhookDeliveryStatus statut, Long codeReponse, BigInteger tentative) {
        SubscriberJournal journal = dataManager.create(SubscriberJournal.class);
        journal.setSaisieTaux(taux);
        journal.setSubscriber(abonne);
        journal.setTimeSent(OffsetDateTime.now());
        journal.setCreatedDate(OffsetDateTime.now());
        journal.setWebhookStatus(String.valueOf(statut));
        journal.setHttpCode(codeReponse);
        journal.setAttempts(tentative);
        return dataManager.save(journal);
    }

    private SubscriberJournal updateJournal(SubscriberJournal journal, WebhookDeliveryStatus statut, Long codeReponse, BigInteger tentative) {
        journal.setTimeSent(OffsetDateTime.now());
        journal.setLastModifiedDate(OffsetDateTime.now());
        journal.setWebhookStatus(String.valueOf(statut));
        journal.setHttpCode(codeReponse);
        journal.setAttempts(tentative);
        return dataManager.save(journal);
    }

    private void construirePayloadFortuna(PayloadFortuna payload, SaisieTaux taux) {
        payload.setId(genererProchainIdFortuna());
        payload.setCurrency(taux.getDevise().getCode());
        payload.setValueDate(taux.getDateValeur() != null ? taux.getDateValeur().atStartOfDay() : null);
        payload.setBuyRate(taux.getTauxAchat());
        payload.setSellRate(taux.getTauxVente());
        payload.setTransferBuyRate(taux.getTauxTransfertAchat());
        payload.setTransferSellRate(taux.getTauxTransfertVente());
        payload.setFixingRate(taux.getFixing());
    }

    private void construirePayloadIroco(PayloadIroco payload, SaisieTaux taux) {
        payload.setId(Math.toIntExact(genererProchainIdIroco()));
        payload.setDaTauxCh(taux.getDateValeur() != null ? String.valueOf(taux.getDateValeur().atStartOfDay()) : null);
        payload.setFromCurrency(taux.getDeviseReference().getCode());
        payload.setToCurrency(String.valueOf(taux.getDevise().getCode()));
    }

    private void construirePayloadBaobab(PayloadBaobab payload, SaisieTaux taux) {
        payload.setNuIdDevise(taux.getDevise().getCode());
        payload.setChReference(taux.getDeviseReference().getCode());
        payload.setDaDateOperation(taux.getDateValeur() != null
                ? java.sql.Date.valueOf(taux.getDateValeur())
                : null);
        payload.setChDescription(taux.getDescription());
        payload.setNuTauxAchat(taux.getTauxAchat() != null ? new BigDecimal(taux.getTauxAchat()) : null);
        payload.setNuTauxVente(taux.getTauxVente() != null ? new BigDecimal(taux.getTauxVente()) : null);
        payload.setNuTauxTrf(taux.getFixing() != null ? new BigDecimal(taux.getFixing()) : null);
        payload.setChLibInterne("tba_document");
    }

    private Object creerPayloadPourAbonne(Subscriber abonne, SaisieTaux taux) {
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

    private Long genererProchainIdIroco() {
        String url = env.getProperty("iroco.datasource.url");
        String username = env.getProperty("iroco.datasource.username");
        String password = env.getProperty("iroco.datasource.password");

        String sql = "SELECT \"GL_DAILY_RATES_LOCAL_SEQ\".NEXTVAL FROM dual";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getLong(1);
            }
            throw new IllegalStateException("Impossible de générer l'id Iroco : aucune valeur retournée");

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la génération de l'id Iroco", e);
        }
    }
}