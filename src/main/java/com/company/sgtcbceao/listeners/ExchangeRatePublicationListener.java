package com.company.sgtcbceao.listeners;

import com.company.sgtcbceao.entity.ExchangeRate;

import com.company.sgtcbceao.jobs.WebhookDeliveryService;
import io.jmix.core.event.EntityChangedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Objects;

@Component
public class ExchangeRatePublicationListener {

    private static final Logger log = LoggerFactory.getLogger(ExchangeRatePublicationListener.class);

    @Autowired
    private WebhookDeliveryService webhookDeliveryService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onExchangeRateChanged(EntityChangedEvent<ExchangeRate> event) {
        if (event.getType() != EntityChangedEvent.Type.UPDATED) {
            return;
        }
        if (!event.getChanges().isChanged("statut")) {
            return;
        }

        // Recharger l'entité fraîche depuis la base (l'event ne porte que l'id/diff)
        ExchangeRate taux = (ExchangeRate) event.getSource();
        if (Objects.equals(taux.getState().getCode(), "PUBLIE")) {
            log.info("Taux {} passé à Publié, déclenchement de la distribution webhook", taux.getId());
            webhookDeliveryService.publierEtDistribuer(taux);
        }
    }
}