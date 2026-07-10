package com.company.sgtcbceao.view.subscriberjournal;

import com.company.sgtcbceao.entity.SubscriberJournal;
import com.company.sgtcbceao.repository.SubscriberJournalRepository;
import com.company.sgtcbceao.service.SubscriberJournalUpdateService;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.repository.JmixDataRepositoryContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;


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
}