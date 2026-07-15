package com.company.sgtcbceao.scripts;

import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptContext;
import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptResult;
import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptSpec;
import com.company.sgtcbceao.entity.SaisieTaux;
import io.jmix.core.security.CurrentAuthentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component("ValiderTaux")
public class ConfirmExchangeRate implements StepEventScriptSpec {

    @Autowired
    private CurrentAuthentication currentAuthentication;

    private static final String ERREUR_EXECUTION_SCRIPT = "Erreur lors de l'exécution du script: ";
    private static final String ERREUR_CONTEXTE_NULL = "Le contexte ou l'instance est null";
    private static final Logger log = LoggerFactory.getLogger(SaisieTaux.class);

    @Override
    public StepEventScriptResult execute(StepEventScriptContext ctx) {
        try {
            if (ctx == null || ctx.getInstance() == null) {
                log.error(ERREUR_CONTEXTE_NULL);
                return StepEventScriptResult.STOP_WITHOUT_STATE_CHANGE;
            }

            Object instance = ctx.getInstance();
            if (!(instance instanceof SaisieTaux)) {
                log.error("L'instance n'est pas de type SaisieTaux");
                return StepEventScriptResult.STOP_WITHOUT_STATE_CHANGE;
            }

            SaisieTaux saisieTaux = (SaisieTaux) instance;

            saisieTaux.setDateValidation(LocalDateTime.now());
            saisieTaux.setValiderPar(currentAuthentication.getUser().getUsername());

            log.info("Taux validé par " + saisieTaux.getValiderPar()
                    + " le " + saisieTaux.getDateValidation());

            return StepEventScriptResult.CONTINUE;
        } catch (IllegalStateException e) {
            log.error(ERREUR_EXECUTION_SCRIPT + e.getMessage(), e);
            return StepEventScriptResult.STOP_WITHOUT_STATE_CHANGE;
        }
    }
}