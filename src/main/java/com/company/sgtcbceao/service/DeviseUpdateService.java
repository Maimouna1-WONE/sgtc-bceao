package com.company.sgtcbceao.service;

import com.company.sgtcbceao.entity.Devise;
import com.company.sgtcbceao.repository.DeviseRepository;
import io.jmix.core.RemoveDelegate;
import io.jmix.core.SaveContext;
import io.jmix.core.SaveDelegate;
import org.springframework.stereotype.Service;

@Service
public class DeviseUpdateService implements SaveDelegate<Devise>, RemoveDelegate<Devise> {
    private final DeviseRepository deviseRepository;

    public DeviseUpdateService(DeviseRepository deviseRepository) {
        this.deviseRepository = deviseRepository;
    }

    @Override
    public Devise save(Devise devise, SaveContext saveContext) {
        return deviseRepository.save(devise);
    }

    @Override
    public void remove(Devise devise) {
        deviseRepository.delete(devise);
    }
}
