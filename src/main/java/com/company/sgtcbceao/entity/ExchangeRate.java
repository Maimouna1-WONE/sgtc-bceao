package com.company.sgtcbceao.entity;

import bceao.comp.jmix.entitylifecycle.core.entity.lifecycle.EntityLifeCycle;
import bceao.comp.jmix.entitylifecycle.core.entity.lifecycle.EntityLifeCycleInstance;
import bceao.comp.jmix.entitylifecycle.core.entity.state.State;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "EXCHANGE_RATE")
@Entity
public class ExchangeRate implements EntityLifeCycleInstance {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "RATE_TYPE")
    private String rateType;

    @InstanceName
    @Column(name = "DEVISE", length = 3)
    private String currency;

    @Column(name = "DEVISE_REFERENCE", length = 3)
    private String referenceCurrency;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "DATE_VALEUR")
    private LocalDateTime valueDate;

    @Column(name = "TAUX_ACHAT")
    private Double buyRate;

    @Column(name = "TAUX_VENTE")
    private Double sellRate;

    @Column(name = "TAUX_TRANSFERTS_ACHAT")
    private Double transferBuyRate;

    @Column(name = "TAUX_TRANSFERTS_VENTE")
    private Double transferSellRate;

    @Column(name = "TAUX_FIXING")
    private Double fixingRate;

    @Column(name = "TAUX_INVERSE")
    private Double inverseRate;

    @Column(name = "REFERENCE")
    private String reference;

    @Column(name = "DATE_VALIDATION")
    private LocalDateTime availableDate;

    @Column(name = "VALIDATED_BY")
    private String validatedBy;

    @Column(name = "MOTIF_REJET")
    private String rejectionReason;

    @JoinColumn(name = "CH_CODE_ETAT", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private State state;

    @JoinColumn(name = "CH_CODE_WORKFLOW", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private EntityLifeCycle entityLifeCycle;

    @CreatedBy
    @Column(name = "CREATED_BY")
    private String createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE")
    private OffsetDateTime createdDate;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY")
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE")
    private OffsetDateTime lastModifiedDate;

    public void setRateType(RateTypeEnum rateType) {
        this.rateType = rateType == null ? null : rateType.getId();
    }

    public RateTypeEnum getRateType() {
        return rateType == null ? null : RateTypeEnum.fromId(rateType);
    }

    public LocalDateTime getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(LocalDateTime availableDate) {
        this.availableDate = availableDate;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getValidatedBy() {
        return validatedBy;
    }

    public void setValidatedBy(String validatedBy) {
        this.validatedBy = validatedBy;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Double getInverseRate() {
        return inverseRate;
    }

    public void setInverseRate(Double inverseRate) {
        this.inverseRate = inverseRate;
    }

    public Double getFixingRate() {
        return fixingRate;
    }

    public void setFixingRate(Double fixingRate) {
        this.fixingRate = fixingRate;
    }

    public Double getTransferSellRate() {
        return transferSellRate;
    }

    public void setTransferSellRate(Double transferSellRate) {
        this.transferSellRate = transferSellRate;
    }

    public Double getTransferBuyRate() {
        return transferBuyRate;
    }

    public void setTransferBuyRate(Double transferBuyRate) {
        this.transferBuyRate = transferBuyRate;
    }

    public Double getSellRate() {
        return sellRate;
    }

    public void setSellRate(Double sellRate) {
        this.sellRate = sellRate;
    }

    public Double getBuyRate() {
        return buyRate;
    }

    public void setBuyRate(Double buyRate) {
        this.buyRate = buyRate;
    }

    public LocalDateTime getValueDate() {
        return valueDate;
    }

    public void setValueDate(LocalDateTime valueDate) {
        this.valueDate = valueDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReferenceCurrency() {
        return referenceCurrency;
    }

    public void setReferenceCurrency(String referenceCurrency) {
        this.referenceCurrency = referenceCurrency;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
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

    public void setEntityLifeCycle(EntityLifeCycle entityLifeCycle) {
        this.entityLifeCycle = entityLifeCycle;
    }

    public EntityLifeCycle getEntityLifeCycle() {
        return entityLifeCycle;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }
}