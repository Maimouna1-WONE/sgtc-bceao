package com.company.sgtcbceao.view.exchangerate;

import bceao.comp.jmix.entitylifecycle.view.lifecylestandarddetail.LifeCyleStandardDetailView;
import com.company.sgtcbceao.entity.ExchangeRate;
import com.company.sgtcbceao.entity.RateTypeEnum;
import com.company.sgtcbceao.repository.ExchangeRateRepository;
import com.company.sgtcbceao.service.ExchangeRateUpdateService;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.component.HasEnabled;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.router.Route;
import io.jmix.core.EntityStates;
import io.jmix.core.FetchPlan;
import io.jmix.core.SaveContext;
import io.jmix.flowui.model.InstanceContainer;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Route(value = "exchange-rates/:id", layout = MainView.class)
@ViewController(id = "ExchangeRate.detail")
@ViewDescriptor(path = "exchange-rate-detail-view.xml")
@EditedEntityContainer("exchangeRateDc")
public class ExchangeRateDetailView extends LifeCyleStandardDetailView<ExchangeRate> {

    @Autowired
    private ExchangeRateRepository repository;

    @Autowired
    private ExchangeRateUpdateService updateService;

    @Autowired
    private EntityStates entityStates;

    @ViewComponent
    private FormLayout.FormItem buyRateFormItem;
    @ViewComponent
    private FormLayout.FormItem sellRateFormItem;
    @ViewComponent
    private FormLayout.FormItem transferBuyRateFormItem;
    @ViewComponent
    private FormLayout.FormItem transferSellRateFormItem;
    @ViewComponent
    private FormLayout.FormItem fixingRateFormItem;
    @ViewComponent
    private FormLayout.FormItem inverseRateFormItem;

    @Install(to = "exchangeRateDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private Optional<ExchangeRate> loadDelegate(Object id, FetchPlan fetchPlan) {
        return repository.findById((UUID) id, fetchPlan);
    }

    @Install(target = Target.DATA_CONTEXT)
    private Set<Object> saveDelegate(SaveContext saveContext) {
        return Set.of(updateService.save(getEditedEntity(), saveContext));
    }

    @Subscribe
    public void onBeforeShow(final BeforeShowEvent event) {
        boolean isNew = entityStates.isNew(getEditedEntity());

        List<String> fieldsToToggle = List.of(
                "validatedByField", "availableDateField"
        );

        for (String fieldId : fieldsToToggle) {
            HasEnabled field = (HasEnabled) getContent().findComponent(fieldId)
                    .orElseThrow();
            field.setEnabled(!isNew);
        }

        updateRateFieldsVisibility(getEditedEntity());
    }

    @Subscribe(id = "exchangeRateDc", target = Target.DATA_CONTAINER)
    public void onExchangeRateDcItemChange(InstanceContainer.ItemChangeEvent<ExchangeRate> event) {
        if (event.getItem() != null) {
            updateRateFieldsVisibility(event.getItem());
        }
    }

    @Subscribe(id = "exchangeRateDc", target = Target.DATA_CONTAINER)
    public void onExchangeRateDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<ExchangeRate> event) {
        if ("rateType".equals(event.getProperty())) {
            updateRateFieldsVisibility(event.getItem());
        }
    }


    private void updateRateFieldsVisibility(ExchangeRate entity) {
        RateTypeEnum type = entity.getRateType();

        buyRateFormItem.setVisible(type == RateTypeEnum.BUYRATE || entity.getBuyRate() != null);
        sellRateFormItem.setVisible(type == RateTypeEnum.SELLRATE || entity.getSellRate() != null);
        transferBuyRateFormItem.setVisible(type == RateTypeEnum.TRANSFERBUYRATE || entity.getTransferBuyRate() != null);
        transferSellRateFormItem.setVisible(type == RateTypeEnum.TRANSFERSELLRATE || entity.getTransferSellRate() != null);
        fixingRateFormItem.setVisible(type == RateTypeEnum.FIXINGRATE || entity.getFixingRate() != null);
        inverseRateFormItem.setVisible(type == RateTypeEnum.INVERSERATE || entity.getInverseRate() != null);
    }
}