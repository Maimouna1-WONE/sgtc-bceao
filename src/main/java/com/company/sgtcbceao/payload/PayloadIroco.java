package com.company.sgtcbceao.payload;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.Store;
import io.jmix.data.DdlGeneration;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Store(name = "iroco")
@Table(name = "GL_DAILY_RATES_LOCAL")
@Entity
public class PayloadIroco {
    @JmixGeneratedValue
    @Column(name = "ID")
    @Id
    private Integer id;

    @Column(name = "\"ATTRIBUTE1\"", length = 150)
    private String attribute1;

    @Column(name = "\"ATTRIBUTE10\"", length = 150)
    private String attribute10;

    @Column(name = "\"ATTRIBUTE11\"", length = 150)
    private String attribute11;

    @Column(name = "\"ATTRIBUTE12\"", length = 150)
    private String attribute12;

    @Column(name = "\"ATTRIBUTE13\"", length = 150)
    private String attribute13;

    @Column(name = "\"ATTRIBUTE14\"", length = 150)
    private String attribute14;

    @Column(name = "\"ATTRIBUTE15\"", length = 150)
    private String attribute15;

    @Column(name = "\"ATTRIBUTE2\"", length = 150)
    private String attribute2;

    @Column(name = "\"ATTRIBUTE3\"", length = 150)
    private String attribute3;

    @Column(name = "\"ATTRIBUTE4\"", length = 150)
    private String attribute4;

    @Column(name = "\"ATTRIBUTE5\"", length = 150)
    private String attribute5;

    @Column(name = "\"ATTRIBUTE6\"", length = 150)
    private String attribute6;

    @Column(name = "\"ATTRIBUTE7\"", length = 150)
    private String attribute7;

    @Column(name = "\"ATTRIBUTE8\"", length = 150)
    private String attribute8;

    @Column(name = "\"ATTRIBUTE9\"", length = 150)
    private String attribute9;

    @Column(name = "CONTEXT", length = 150)
    private String context;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONVERSION_DATE")
    private Date conversionDate;

    @Column(name = "CONVERSION_RATE", precision = 19, scale = 2)
    private BigDecimal conversionRate;

    @Column(name = "CONVERSION_TYPE", length = 30)
    private String conversionType;

    @Column(name = "CREATED_BY", length = 20)
    private String createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATION_DATE")
    private Date creationDate;

    @Column(name = "DA_TAUX_CH", length = 20)
    private String daTauxCh;

    @Column(name = "FROM_CURRENCY", length = 15)
    private String fromCurrency;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LAST_UPDATE_DATE")
    private Date lastUpdateDate;

    @Column(name = "LAST_UPDATE_LOGIN")
    private Integer lastUpdateLogin;

    @Column(name = "LAST_UPDATED_BY", length = 20)
    private String lastUpdatedBy;

    @Column(name = "RATE_SOURCE_CODE", length = 15)
    private String rateSourceCode;

    @Column(name = "STATUS_CODE", length = 1)
    private String statusCode;

    @Column(name = "TO_CURRENCY", length = 15)
    private String toCurrency;

    public String getToCurrency() {
        return toCurrency;
    }

    public void setToCurrency(String toCurrency) {
        this.toCurrency = toCurrency;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getRateSourceCode() {
        return rateSourceCode;
    }

    public void setRateSourceCode(String rateSourceCode) {
        this.rateSourceCode = rateSourceCode;
    }

    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public Integer getLastUpdateLogin() {
        return lastUpdateLogin;
    }

    public void setLastUpdateLogin(Integer lastUpdateLogin) {
        this.lastUpdateLogin = lastUpdateLogin;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }

    public String getDaTauxCh() {
        return daTauxCh;
    }

    public void setDaTauxCh(String daTauxCh) {
        this.daTauxCh = daTauxCh;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getConversionType() {
        return conversionType;
    }

    public void setConversionType(String conversionType) {
        this.conversionType = conversionType;
    }

    public BigDecimal getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }

    public Date getConversionDate() {
        return conversionDate;
    }

    public void setConversionDate(Date conversionDate) {
        this.conversionDate = conversionDate;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public String getAttribute9() {
        return attribute9;
    }

    public void setAttribute9(String attribute9) {
        this.attribute9 = attribute9;
    }

    public String getAttribute8() {
        return attribute8;
    }

    public void setAttribute8(String attribute8) {
        this.attribute8 = attribute8;
    }

    public String getAttribute7() {
        return attribute7;
    }

    public void setAttribute7(String attribute7) {
        this.attribute7 = attribute7;
    }

    public String getAttribute6() {
        return attribute6;
    }

    public void setAttribute6(String attribute6) {
        this.attribute6 = attribute6;
    }

    public String getAttribute5() {
        return attribute5;
    }

    public void setAttribute5(String attribute5) {
        this.attribute5 = attribute5;
    }

    public String getAttribute4() {
        return attribute4;
    }

    public void setAttribute4(String attribute4) {
        this.attribute4 = attribute4;
    }

    public String getAttribute3() {
        return attribute3;
    }

    public void setAttribute3(String attribute3) {
        this.attribute3 = attribute3;
    }

    public String getAttribute2() {
        return attribute2;
    }

    public void setAttribute2(String attribute2) {
        this.attribute2 = attribute2;
    }

    public String getAttribute15() {
        return attribute15;
    }

    public void setAttribute15(String attribute15) {
        this.attribute15 = attribute15;
    }

    public String getAttribute14() {
        return attribute14;
    }

    public void setAttribute14(String attribute14) {
        this.attribute14 = attribute14;
    }

    public String getAttribute13() {
        return attribute13;
    }

    public void setAttribute13(String attribute13) {
        this.attribute13 = attribute13;
    }

    public String getAttribute12() {
        return attribute12;
    }

    public void setAttribute12(String attribute12) {
        this.attribute12 = attribute12;
    }

    public String getAttribute11() {
        return attribute11;
    }

    public void setAttribute11(String attribute11) {
        this.attribute11 = attribute11;
    }

    public String getAttribute10() {
        return attribute10;
    }

    public void setAttribute10(String attribute10) {
        this.attribute10 = attribute10;
    }

    public String getAttribute1() {
        return attribute1;
    }

    public void setAttribute1(String attribute1) {
        this.attribute1 = attribute1;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}