package com.company.sgtcbceao.service;

import com.company.sgtcbceao.entity.Subscriber;
import com.company.sgtcbceao.repository.SubscriberRepository;
import io.jmix.core.RemoveDelegate;
import io.jmix.core.SaveContext;
import io.jmix.core.SaveDelegate;
import org.springframework.stereotype.Service;

@Service
public class SubscriberUpdateService implements SaveDelegate<Subscriber>, RemoveDelegate<Subscriber> {
    private final SubscriberRepository subscriberRepository;

    public SubscriberUpdateService(SubscriberRepository subscriberRepository) {
        this.subscriberRepository = subscriberRepository;
    }

    @Override
    public Subscriber save(Subscriber subscriber, SaveContext saveContext) {
        return subscriberRepository.save(subscriber);
    }

    @Override
    public void remove(Subscriber subscriber) {
        subscriberRepository.delete(subscriber);
    }
}
