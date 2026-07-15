package com.company.sgtcbceao.view.devise;

import com.company.sgtcbceao.entity.Devise;
import com.company.sgtcbceao.repository.DeviseRepository;
import com.company.sgtcbceao.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.repository.JmixDataRepositoryContext;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;

@Route(value = "devises", layout = MainView.class)
@ViewController(id = "tauxchange_Devise.list")
@ViewDescriptor(path = "devise-list-view.xml")
@LookupComponent("devisesDataGrid")
@DialogMode(width = "64em")
public class DeviseListView extends StandardListView<Devise> {

    @Autowired
    private DeviseRepository repository;

    @Install(to = "devisesDl", target = Target.DATA_LOADER, subject = "loadFromRepositoryDelegate")
    private List<Devise> loadDelegate(Pageable pageable, JmixDataRepositoryContext context) {
        return repository.findAllSlice(pageable, context).getContent();
    }

    @Install(to = "devisesDataGrid.removeAction", subject = "delegate")
    private void devisesDataGridRemoveDelegate(final Collection<Devise> collection) {
        repository.deleteAll(collection);
    }

    @Install(to = "pagination", subject = "totalCountByRepositoryDelegate")
    private Long paginationTotalCountByRepositoryDelegate(final JmixDataRepositoryContext context) {
        return repository.count(context);
    }
}