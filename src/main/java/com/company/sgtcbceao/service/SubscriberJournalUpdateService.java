package com.company.sgtcbceao.service;

import com.company.sgtcbceao.entity.SubscriberJournal;
import com.company.sgtcbceao.repository.SubscriberJournalRepository;
import io.jmix.core.RemoveDelegate;
import io.jmix.core.SaveContext;
import io.jmix.core.SaveDelegate;
import org.springframework.stereotype.Service;

@Service
public class SubscriberJournalUpdateService implements SaveDelegate<SubscriberJournal>, RemoveDelegate<SubscriberJournal> {
    private final SubscriberJournalRepository subscriberJournalRepository;

    public SubscriberJournalUpdateService(SubscriberJournalRepository subscriberJournalRepository) {
        this.subscriberJournalRepository = subscriberJournalRepository;
    }

    @Override
    public SubscriberJournal save(SubscriberJournal subscriberJournal, SaveContext saveContext) {
        return subscriberJournalRepository.save(subscriberJournal);
    }

    @Override
    public void remove(SubscriberJournal subscriberJournal) {
        subscriberJournalRepository.delete(subscriberJournal);
    }
}
