package com.company.sgtcbceao.view.saisietaux;

import bceao.comp.jmix.entitylifecycle.view.lifecylestandarddetail.LifeCyleStandardDetailView;
import com.company.sgtcbceao.entity.Devise;
import com.company.sgtcbceao.entity.SaisieTaux;
import com.company.sgtcbceao.entity.TypeSaisie;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.querycondition.PropertyCondition;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.select.JmixSelect;
import io.jmix.flowui.model.DataContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.Nullable;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Route(value = "saisie-taux/:id", layout = MainView.class)
@ViewController(id = "tauxchange_SaisieTaux.detail")
@ViewDescriptor(path = "saisie-taux-detail-view.xml")
@EditedEntityContainer("saisieTauxDc")
public class SaisieTauxDetailView extends LifeCyleStandardDetailView<SaisieTaux> {

    @ViewComponent
    private JmixSelect<TypeSaisie> typeSaisieField;

    @ViewComponent
    private FormLayout.FormItem dateValeurItem;

    @ViewComponent
    private FormLayout.FormItem dateDebutItem;

    @ViewComponent
    private FormLayout.FormItem dateFinItem;

    @Autowired
    private DataManager dataManager;

    @Autowired
    private Notifications notifications;

    private DataContext getDataContext() {
        return getViewData().getDataContext();
    }

    @Subscribe
    public void onInitEntity(InitEntityEvent<SaisieTaux> event) {
        Devise xof = dataManager.load(Devise.class)
                .condition(PropertyCondition.equal("code", "XOF"))
                .one();
        event.getEntity().setDeviseReference(xof);
    }

    @Subscribe
    public void onInit(InitEvent event) {
        typeSaisieField.addValueChangeListener(this::updateDateFieldsVisibility);
        getDataContext().addPreSaveListener(this::onPreSave);
    }

    @Subscribe
    public void onReady(ReadyEvent event) {
        updateDateFieldsVisibility(null);
    }

    private void updateDateFieldsVisibility(
            @Nullable AbstractField.ComponentValueChangeEvent<Select<TypeSaisie>, TypeSaisie> event) {
        TypeSaisie type = typeSaisieField.getValue();

        boolean isDateUnique = type == TypeSaisie.DATE_UNIQUE;
        boolean isFourchette = type == TypeSaisie.FOURCHETTE;

        dateValeurItem.setVisible(isDateUnique);
        dateDebutItem.setVisible(isFourchette);
        dateFinItem.setVisible(isFourchette);
    }

    @Subscribe
    protected void onBeforeSave(StandardDetailView.BeforeSaveEvent event) {
        SaisieTaux entity = getEditedEntity();
        TypeSaisie type = entity.getTypeSaisie();

        if (type == TypeSaisie.DATE_UNIQUE) {
            entity.setDateDebut(null);
            entity.setDateFin(null);
            return;
        }

        if (type == TypeSaisie.FOURCHETTE) {
            LocalDate debut = entity.getDateDebut();
            LocalDate fin = entity.getDateFin();

            if (debut == null || fin == null || fin.isBefore(debut)) {
                notifications.create("Veuillez saisir une période Du/Au valide")
                        .withType(Notifications.Type.ERROR)
                        .show();
                event.preventSave();
            }
        }
    }

    /**
     * Exécuté par le DataContext juste avant la persistance réelle,
     * après tous les BeforeSaveEvent (donc après l'assignation
     * de l'état / du workflow par la librairie entitylifecycle).
     */
    private void onPreSave(DataContext.PreSaveEvent event) {
        SaisieTaux entity = getEditedEntity();

        if (entity.getTypeSaisie() != TypeSaisie.FOURCHETTE) {
            return;
        }

        LocalDate debut = entity.getDateDebut();
        LocalDate fin = entity.getDateFin();

        if (debut == null || fin == null || fin.isBefore(debut)) {
            return;
        }

        List<LocalDate> dates = debut.datesUntil(fin.plusDays(1))
                .collect(Collectors.toList());

        // La ligne éditée devient la 1ère date de la plage
        entity.setDateValeur(dates.get(0));
        entity.setDateDebut(null);
        entity.setDateFin(null);
        entity.setTypeSaisie(TypeSaisie.DATE_UNIQUE);

        DataContext dataContext = getDataContext();

        for (int i = 1; i < dates.size(); i++) {
            SaisieTaux copy = dataContext.create(SaisieTaux.class);
            copy.setDevise(entity.getDevise());
            copy.setDeviseReference(entity.getDeviseReference());
            copy.setDescription(entity.getDescription());
            copy.setTauxAchat(entity.getTauxAchat());
            copy.setTauxVente(entity.getTauxVente());
            copy.setTauxTransfertAchat(entity.getTauxTransfertAchat());
            copy.setTauxTransfertVente(entity.getTauxTransfertVente());
            copy.setFixing(entity.getFixing());
            copy.setInverse(entity.getInverse());
            copy.setTypeSaisie(TypeSaisie.DATE_UNIQUE);
            copy.setDateValeur(dates.get(i));
            copy.setState(entity.getState());
            copy.setEntityLifeCycle(entity.getEntityLifeCycle());
        }
    }
}