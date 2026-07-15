package com.company.sgtcbceao.jobs;

import com.company.sgtcbceao.entity.*;
import io.jmix.email.EmailInfo;
import io.jmix.email.EmailInfoBuilder;
import io.jmix.email.Emailer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class WebhookAlertService {

    private static final Logger log = LoggerFactory.getLogger(WebhookAlertService.class);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Autowired
    private Emailer emailer;

    // Email(s) de l'administrateur SCGTC, configurable dans application.properties
    @Value("${scgtc.webhook.admin-email}")
    private String adminEmail;

    @Value("${scgtc.webhook.mail-from:noreply@bceao.int}")
    private String fromAddress;

    public void envoyerAlerteEchecDefinitif(SaisieTaux taux, Subscriber abonne, SubscriberJournal journal) {
        try {
            String sujet = "[SCGTC] Échec définitif de livraison webhook — " + abonne.getApplicationName();
            String corps = construireCorpsMessage(taux, abonne, journal);

            EmailInfo emailInfo = EmailInfoBuilder.create()
                    .setAddresses(adminEmail)
                    .setFrom(fromAddress)
                    .setSubject(sujet)
                    .setBody(corps)
                    .setBodyContentType("text/plain; charset=UTF-8")
                    .build();

            emailer.sendEmail(emailInfo);

            log.info("Alerte envoyée à {} pour échec définitif vers {}", adminEmail, abonne.getApplicationName());

        } catch (Exception e) {
            // Une alerte qui échoue ne doit jamais faire remonter d'exception dans le flux métier
            log.error("Impossible d'envoyer l'e-mail d'alerte pour {} : {}",
                    abonne.getApplicationName(), e.getMessage(), e);
        }
    }

    private String construireCorpsMessage(SaisieTaux taux, Subscriber abonne, SubscriberJournal journal) {
        StringBuilder sb = new StringBuilder();
        sb.append("Échec définitif de distribution d'un taux de change après 3 tentatives.\n\n");
        sb.append("Application concernée : ").append(abonne.getApplicationName()).append("\n");
        sb.append("URL cible : ").append(abonne.getApplicationUrl()).append("\n");
        sb.append("Devise : ").append(taux.getDevise()).append("\n");
        sb.append("Date et heure de l'échec : ")
                .append(journal.getCreatedDate() != null ? journal.getCreatedDate().format(DATE_FORMAT) : "N/A")
                .append("\n");
        sb.append("Code de réponse HTTP : ")
                .append(journal.getHttpCode() != null ? journal.getHttpCode() : "Aucune réponse (timeout/erreur réseau)")
                .append("\n");
        sb.append("Nombre de tentatives effectuées : ").append(journal.getAttempts()).append("\n\n");
        sb.append("Merci de vérifier la disponibilité de l'application concernée et, ")
                .append("si nécessaire, de relancer manuellement la distribution depuis l'écran de journal SCGTC.\n");
        return sb.toString();
    }
}