package com.company.sgtcbceao.scripts;

import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptContext;
import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptResult;
import bceao.comp.jmix.entitylifecycle.core.script.stepevent.StepEventScriptSpec;
import com.company.sgtcbceao.entity.SaisieTaux;
import com.vaadin.flow.component.textfield.TextArea;
import io.jmix.flowui.Dialogs;
import io.jmix.flowui.app.inputdialog.DialogActions;
import io.jmix.flowui.app.inputdialog.DialogOutcome;
import io.jmix.flowui.app.inputdialog.InputParameter;
import io.jmix.flowui.view.View;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component("RejeterTaux")
public class RejectExchangeRate extends View<com.vaadin.flow.component.Component> implements StepEventScriptSpec {

    private static final String ERREUR_EXECUTION_SCRIPT = "Erreur lors de l'exécution du script: ";
    private static final String ERREUR_CONTEXTE_NULL = "Le contexte ou l'instance est null";
    private static final Logger log = LoggerFactory.getLogger(SaisieTaux.class);

    @Autowired
    private Dialogs dialogs; // io.jmix.flowui.Dialogs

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

            dialogs.createInputDialog(this)
                    .withHeader("Commentaire")
                    .withParameters(
                            InputParameter.parameter("comment")
                                    .withField(TextArea::new)
                                    .withLabel("Votre commentaire")
                                    .withRequired(true)
                    )
                    .withActions(DialogActions.OK_CANCEL)
                    .withCloseListener(closeEvent -> {
                        if (closeEvent.closedWith(DialogOutcome.OK)) {
                            String comment = closeEvent.getValue("comment");
                            saisieTaux.setMotifRejet(comment);
                        }
                        // si CANCEL : on ne touche pas à motifRejet
                    })
                    .open();

            return StepEventScriptResult.CONTINUE;
        } catch (IllegalStateException e) {
            log.error(ERREUR_EXECUTION_SCRIPT + e.getMessage(), e);
            return StepEventScriptResult.STOP_WITHOUT_STATE_CHANGE;
        }
    }
}