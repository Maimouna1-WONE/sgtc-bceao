package com.company.sgtcbceao.payload;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.Store;
import io.jmix.data.DdlGeneration;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Store(name = "fortuna")
@Table(name = "frt_taux_change_xof")
@Entity
public class PayloadFortuna {
    @JmixGeneratedValue
    @Column(name = "id", nullable = false)
    @Id
    private Long id;

    @Column(name = "ch_code_devise", length = 3)
    private String currency;

    @Column(name = "da_valeur")
    private LocalDateTime valueDate;

    @Column(name = "nu_taux_achat")
    private Double buyRate;

    @Column(name = "nu_taux_vente")
    private Double sellRate;

    @Column(name = "nu_taux_trf_achat")
    private Double transferBuyRate;

    @Column(name = "nu_taux_trf_vente")
    private Double transferSellRate;

    @Column(name = "nu_fxing")
    private Double fixingRate;

    @CreatedBy
    @Column(name = "user_create")
    private String createdBy;

    @CreatedDate
    @Column(name = "da_create")
    private OffsetDateTime createdDate;

    @LastModifiedBy
    @Column(name = "user_modif")
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "da_modif")
    private OffsetDateTime lastModifiedDate;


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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}