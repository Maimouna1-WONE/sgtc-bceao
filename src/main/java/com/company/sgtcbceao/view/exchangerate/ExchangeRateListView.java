package com.company.sgtcbceao.view.exchangerate;

import com.company.sgtcbceao.entity.ExchangeRate;
import com.company.sgtcbceao.repository.ExchangeRateRepository;
import com.company.sgtcbceao.service.ExchangeRateUpdateService;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.repository.JmixDataRepositoryContext;
import io.jmix.flowui.Dialogs;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.ViewNavigators;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;

@Route(value = "exchange-rates", layout = MainView.class)
@ViewController(id = "ExchangeRate.list")
@ViewDescriptor(path = "exchange-rate-list-view.xml")
@LookupComponent("exchangeRatesDataGrid")
@DialogMode(width = "64em")
public class ExchangeRateListView extends StandardListView<ExchangeRate> {

    private static final Logger log =
            LoggerFactory.getLogger(ExchangeRateListView.class);

    @Autowired
    private ExchangeRateRepository repository;

    @Autowired
    private ExchangeRateUpdateService updateService;

    @Autowired
    private Dialogs dialogs;

    @Autowired
    private DataManager dataManager;

    @Autowired
    private Notifications notifications;

    @ViewComponent
    private CollectionLoader<ExchangeRate> exchangeRatesDl;

    @ViewComponent
    private DataGrid<ExchangeRate> exchangeRatesDataGrid;


    @Autowired
    private ViewNavigators viewNavigators;

    @Install(
            to = "exchangeRatesDl",
            target = Target.DATA_LOADER,
            subject = "loadFromRepositoryDelegate"
    )
    private List<ExchangeRate> loadDelegate(
            Pageable pageable,
            JmixDataRepositoryContext context) {

        return repository
                .findAllSlice(pageable, context)
                .getContent();
    }

    @Install(
            to = "pagination",
            subject = "totalCountByRepositoryDelegate"
    )
    private Long paginationTotalCountByRepositoryDelegate(
            final JmixDataRepositoryContext context) {

        return repository.count(context);
    }

    @Install(
            to = "exchangeRatesDataGrid.removeAction",
            subject = "delegate"
    )
    private void exchangeRatesDataGridRemoveDelegate(
            final Collection<ExchangeRate> collection) {

        collection.forEach(updateService::remove);
    }

    @Subscribe
    public void onInit(InitEvent event) {
    }
}