package com.company.sgtcbceao.payload;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.Store;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@JmixEntity
@Store(name = "baobab")
@Table(name = "TBA_DOCUMENT")
@Entity
public class PayloadBaobab {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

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
}