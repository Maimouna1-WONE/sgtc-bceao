package com.company.sgtcbceao.view.devise;

import com.company.sgtcbceao.entity.Devise;
import com.company.sgtcbceao.repository.DeviseRepository;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.FetchPlan;
import io.jmix.core.SaveContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Route(value = "devises/:id", layout = MainView.class)
@ViewController(id = "tauxchange_Devise.detail")
@ViewDescriptor(path = "devise-detail-view.xml")
@EditedEntityContainer("deviseDc")
public class DeviseDetailView extends StandardDetailView<Devise> {

    @Autowired
    private DeviseRepository repository;

    @Install(to = "deviseDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private Optional<Devise> loadDelegate(UUID id, FetchPlan fetchPlan) {
        return repository.findById(id, fetchPlan);
    }

    @Install(target = Target.DATA_CONTEXT)
    private Set<Object> saveDelegate(SaveContext saveContext) {
        return Set.of(repository.save(getEditedEntity()));
    }
}