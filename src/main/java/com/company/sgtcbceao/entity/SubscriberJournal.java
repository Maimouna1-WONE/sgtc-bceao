package com.company.sgtcbceao.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigInteger;
import java.time.OffsetDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "SUBSCRIBER_JOURNAL", indexes = {
        @Index(name = "IDX_SUBSCRIBER_JOURNAL_SUBSCRIBER", columnList = "SUBSCRIBER_ID"),
        @Index(name = "IDX_SUBSCRIBER_JOURNAL_EXCHANGE_RATE", columnList = "EXCHANGE_RATE_ID")
})
@Entity
public class SubscriberJournal {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "WEBHOOK_STATUS")
    private String webhookStatus;

    @Column(name = "HTTP_CODE")
    private Long httpCode;

    @JoinColumn(name = "EXCHANGE_RATE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ExchangeRate exchangeRate;

    @JoinColumn(name = "SUBSCRIBER_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Subscriber subscriber;

    @Column(name = "HEURE_ENVOI")
    private OffsetDateTime timeSent;

    @CreatedBy
    @Column(name = "CREATED_BY")
    private String createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE")
    private OffsetDateTime createdDate;

    @Column(name = "NB_TENTATIVES", precision = 19)
    private BigInteger attempts;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY")
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE")
    private OffsetDateTime lastModifiedDate;

    public ExchangeRate getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(ExchangeRate exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public String getWebhookStatus() {
        return webhookStatus;
    }

    public void setWebhookStatus(String webhookStatus) {
        this.webhookStatus = webhookStatus;
    }

    public Long getHttpCode() {
        return httpCode;
    }

    public void setHttpCode(Long httpCode) {
        this.httpCode = httpCode;
    }

    public BigInteger getAttempts() {
        return attempts;
    }

    public void setAttempts(BigInteger attempts) {
        this.attempts = attempts;
    }

    public OffsetDateTime getTimeSent() {
        return timeSent;
    }

    public void setTimeSent(OffsetDateTime timeSent) {
        this.timeSent = timeSent;
    }

    public Subscriber getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(Subscriber subscriber) {
        this.subscriber = subscriber;
    }

    public OffsetDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(OffsetDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public OffsetDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(OffsetDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}