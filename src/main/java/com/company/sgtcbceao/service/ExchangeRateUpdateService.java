package com.company.sgtcbceao.service;

import com.company.sgtcbceao.entity.ExchangeRate;
import com.company.sgtcbceao.repository.ExchangeRateRepository;
import io.jmix.core.RemoveDelegate;
import io.jmix.core.SaveContext;
import io.jmix.core.SaveDelegate;
import org.springframework.stereotype.Service;

@Service
public class ExchangeRateUpdateService implements SaveDelegate<ExchangeRate>, RemoveDelegate<ExchangeRate> {
    private final ExchangeRateRepository exchangeRateRepository;

    public ExchangeRateUpdateService(ExchangeRateRepository exchangeRateRepository) {
        this.exchangeRateRepository = exchangeRateRepository;
    }

    @Override
    public ExchangeRate save(ExchangeRate exchangeRate, SaveContext saveContext) {
        return exchangeRateRepository.save(exchangeRate);
    }

    @Override
    public void remove(ExchangeRate exchangeRate) {
        exchangeRateRepository.delete(exchangeRate);
    }
}
