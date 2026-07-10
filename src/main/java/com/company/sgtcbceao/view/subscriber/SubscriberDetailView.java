package com.company.sgtcbceao.view.subscriber;

import bceao.comp.jmix.entitylifecycle.view.lifecylestandarddetail.LifeCyleStandardDetailView;
import com.company.sgtcbceao.entity.ExchangeRate;
import com.company.sgtcbceao.entity.Subscriber;
import com.company.sgtcbceao.repository.SubscriberRepository;
import com.company.sgtcbceao.service.SubscriberUpdateService;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.FetchPlan;
import io.jmix.core.SaveContext;
import io.jmix.core.repository.JmixDataRepositoryContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Route(value = "subscribers/:id", layout = MainView.class)
@ViewController(id = "Subscriber.detail")
@ViewDescriptor(path = "subscriber-detail-view.xml")
@EditedEntityContainer("subscriberDc")
public class SubscriberDetailView extends StandardDetailView<Subscriber> {

    @Autowired
    private SubscriberRepository repository;

    @Autowired
    private SubscriberUpdateService updateService;


    @Install(to = "subscriberDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private Optional<Subscriber> loadDelegate(Object id, FetchPlan fetchPlan) {
        return repository.findById((UUID) id, fetchPlan);
    }
    @Install(target = Target.DATA_CONTEXT)
    private Set<Object> saveDelegate(SaveContext saveContext) {
        return Set.of(updateService.save(getEditedEntity(), saveContext));
    }
}