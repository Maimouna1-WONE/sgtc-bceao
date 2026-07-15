package com.company.sgtcbceao.view.subscriberjournal;

import com.company.sgtcbceao.entity.SubscriberJournal;
import com.company.sgtcbceao.entity.WebhookDeliveryStatus;
import com.company.sgtcbceao.jobs.WebhookDeliveryService;
import com.company.sgtcbceao.repository.SubscriberJournalRepository;
import com.company.sgtcbceao.service.SubscriberJournalUpdateService;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;
import io.jmix.core.repository.JmixDataRepositoryContext;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.UiComponents;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Route(value = "subscriber-journals", layout = MainView.class)
@ViewController(id = "SubscriberJournal.list")
@ViewDescriptor(path = "subscriber-journal-list-view.xml")
@LookupComponent("subscriberJournalsDataGrid")
@DialogMode(width = "64em")
public class SubscriberJournalListView extends StandardListView<SubscriberJournal> {

    @Autowired
    private SubscriberJournalRepository repository;

    @Autowired
    private SubscriberJournalUpdateService updateService;

    @ViewComponent
    private DataGrid<SubscriberJournal> subscriberJournalsDataGrid;

    @Autowired
    private UiComponents uiComponents;

    @Autowired
    private WebhookDeliveryService webhookDeliveryService;

    @ViewComponent
    private CollectionLoader<SubscriberJournal> subscriberJournalsDl;

    @ViewComponent
    private JmixButton resendWebhookButton;

    @Autowired
    private Notifications notifications;

    // sélection gérée manuellement, indépendante du DataGrid
    private final Set<SubscriberJournal> selectedJournals = new HashSet<>();

    @Install(to = "subscriberJournalsDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private List<SubscriberJournal> loadDelegate(Pageable pageable, JmixDataRepositoryContext context) {
        return repository.findAllSlice(pageable, context).getContent();
    }

    @Install(to = "pagination", subject = "totalCountByRepositoryDelegate")
    private Long paginationTotalCountByRepositoryDelegate(final JmixDataRepositoryContext context) {
        return repository.count(context);
    }

    @Install(to = "subscriberJournalsDataGrid.removeAction", subject = "delegate")
    private void subscriberJournalsDataGridRemoveDelegate(final Collection<SubscriberJournal> collection) {
        collection.forEach(updateService::remove);
    }

    @Subscribe
    public void onInit(final InitEvent event) {
        subscriberJournalsDataGrid.getColumnByKey("reloadColumn")
                .setRenderer(new ComponentRenderer<>(this::createReloadButton));

        subscriberJournalsDataGrid.getColumnByKey("selectColumn")
                .setRenderer(new ComponentRenderer<>(this::createSelectCheckbox));
    }

    private Component createSelectCheckbox(SubscriberJournal journal) {
        Checkbox checkbox = new Checkbox();
        checkbox.setValue(selectedJournals.contains(journal));

        boolean eligible = WebhookDeliveryStatus.ECHEC_TOTAL.getId().equals(journal.getWebhookStatus());
        checkbox.setEnabled(eligible);

        checkbox.addValueChangeListener(e -> {
            if (Boolean.TRUE.equals(e.getValue())) {
                selectedJournals.add(journal);
            } else {
                selectedJournals.remove(journal);
            }
            resendWebhookButton.setEnabled(!selectedJournals.isEmpty());
        });

        return checkbox;
    }

    private Component createReloadButton(SubscriberJournal journal) {
        if (WebhookDeliveryStatus.ECHEC_TOTAL.getId().equals(journal.getWebhookStatus())) {
            JmixButton button = uiComponents.create(JmixButton.class);
            button.setIcon(VaadinIcon.REFRESH.create());
            button.setText("Relancer");
            button.setTooltipText("Relancer l'envoi");
            button.addClickListener(e -> onReloadClick(journal));
            return button;
        }
        return new Span();
    }

    private void onReloadClick(SubscriberJournal journal) {
        webhookDeliveryService.publierEtDistribuerPourUnAbonne(journal);
    }

    @Subscribe("resendWebhookButton")
    public void onResendWebhookButtonClick(final ClickEvent<JmixButton> event) {
        if (selectedJournals.isEmpty()) {
            return;
        }

        int count = selectedJournals.size();
        for (SubscriberJournal journal : selectedJournals) {
            webhookDeliveryService.publierEtDistribuerPourUnAbonne(journal);
        }

        selectedJournals.clear();
        resendWebhookButton.setEnabled(false);
        subscriberJournalsDl.load();

        notifications.create("Webhook renvoyé pour " + count + " élément(s)")
                .withType(Notifications.Type.SUCCESS)
                .show();
    }
}