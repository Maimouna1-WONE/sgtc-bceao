package com.company.sgtcbceao.view.subscriber;

import com.company.sgtcbceao.entity.Subscriber;
import com.company.sgtcbceao.entity.SubscriberStatus;
import com.company.sgtcbceao.repository.SubscriberRepository;
import com.company.sgtcbceao.service.SubscriberUpdateService;
import com.company.sgtcbceao.utils.ApiKeyGenerator;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.component.grid.ItemDoubleClickEvent;
import com.vaadin.flow.component.grid.editor.EditorCloseEvent;
import com.vaadin.flow.component.grid.editor.EditorSaveEvent;
import com.vaadin.flow.router.Route;
import io.jmix.core.EntityStates;
import io.jmix.core.repository.JmixDataRepositoryContext;

import io.jmix.flowui.Notifications;
import io.jmix.flowui.ViewNavigators;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.action.ActionPerformedEvent;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.DataContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;


@Route(value = "subscribers", layout = MainView.class)
@ViewController(id = "Subscriber.list")
@ViewDescriptor(path = "subscriber-list-view.xml")
@LookupComponent("subscribersDataGrid")
@DialogMode(width = "64em")
public class SubscriberListView extends StandardListView<Subscriber> {

    @Autowired
    private SubscriberRepository repository;

    @Autowired
    private SubscriberUpdateService updateService;


    @Install(to = "subscribersDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private List<Subscriber> loadDelegate(Pageable pageable, JmixDataRepositoryContext context) {
        return repository.findAllSlice(pageable, context).getContent();
    }

    @Install(to = "pagination", subject = "totalCountByRepositoryDelegate")
    private Long paginationTotalCountByRepositoryDelegate(final JmixDataRepositoryContext context) {
        return repository.count(context);
    }


    @Install(to = "subscribersDataGrid.removeAction", subject = "delegate")
    private void subscribersDataGridRemoveDelegate(final Collection<Subscriber> collection) {
        collection.forEach(updateService::remove);
    }

    @ViewComponent
    private DataGrid<Subscriber> subscribersDataGrid;

    @ViewComponent
    private CollectionContainer<Subscriber> subscribersDc;

    @ViewComponent
    private DataContext dataContext;

    @Autowired
    private Notifications notifications;

    @Autowired
    private ViewNavigators viewNavigators;

    @Autowired
    private EntityStates entityStates;

    @Install(to = "subscribersDataGrid.@editor", subject = "saveListener")
    private void subscribersDataGridEditorSaveListener(EditorSaveEvent<Subscriber> event) {
        dataContext.save();
    }

    @Subscribe("subscribersDataGrid.createAction")
    public void onSubscribersDataGridCreate(ActionPerformedEvent event) {
        if (subscribersDataGrid.getEditor().isOpen()) {
            notifications.show("Terminez l'édition en cours avant d'en créer une nouvelle");
            return;
        }
        Subscriber newSubscriber = dataContext.create(Subscriber.class);
        newSubscriber.setSubscriberStatus(String.valueOf(SubscriberStatus.ACTIF));

        // Génération automatique d'une clé API unique pour ce nouvel abonné
        String cleApi = ApiKeyGenerator.generer();
        newSubscriber.setToken(cleApi);

        subscribersDc.getMutableItems().addFirst(newSubscriber);
        subscribersDataGrid.select(newSubscriber);
        subscribersDataGrid.getEditor().editItem(newSubscriber);

        notifications.create(
                        "Clé API générée : " + cleApi,
                        "Copiez-la et transmettez-la de façon sécurisée à l'équipe applicative concernée. Elle ne sera plus affichée en clair ensuite.")
                .withType(Notifications.Type.WARNING)
                .show();
    }


    @Subscribe("subscribersDataGrid")
    public void onSubscribersDataGridItemDoubleClick(final ItemDoubleClickEvent<Subscriber> event) {
        viewNavigators.detailView(subscribersDataGrid)
                .editEntity(event.getItem())
                .navigate();
    }


    @Install(to = "subscribersDataGrid.@editor", subject = "closeListener")
    private void subscribersDataGridEditorCloseListener(EditorCloseEvent<Subscriber> event) {
        Subscriber item = event.getItem();
        if (entityStates.isNew(item)) {
            subscribersDc.getMutableItems().remove(item);
        }
    }
}