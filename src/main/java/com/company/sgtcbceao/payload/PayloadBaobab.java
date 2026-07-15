package com.company.sgtcbceao.payload;

import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.Store;
import io.jmix.data.DdlGeneration;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Store(name = "baobab")
@Table(name = "tba_document")
@Entity
public class PayloadBaobab {
    @Column(name = "CH_DESCRIPTION")
    private String chDescription;

    @Column(name = "CH_LIB_INTERNE", nullable = false, length = 100)
    private String chLibInterne;

    @Column(name = "CH_REFERENCE", nullable = false, length = 50)
    private String chReference;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DA_DATE_OPERATION", nullable = false)
    private Date daDateOperation;

    @Column(name = "NU_ID_DEVISE", nullable = false, length = 10)
    private String nuIdDevise;

    @Column(name = "ID", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long nuIdMouvement;

    @Column(name = "NU_TAUX_ACHAT", precision = 15, scale = 3)
    private BigDecimal nuTauxAchat;

    @Column(name = "NU_TAUX_CHANGE", precision = 15, scale = 3)
    private BigDecimal nuTauxChange;

    @Column(name = "NU_TAUX_TRF", precision = 15, scale = 3)
    private BigDecimal nuTauxTrf;

    @Column(name = "NU_TAUX_VENTE", precision = 15, scale = 3)
    private BigDecimal nuTauxVente;

    public BigDecimal getNuTauxVente() {
        return nuTauxVente;
    }

    public void setNuTauxVente(BigDecimal nuTauxVente) {
        this.nuTauxVente = nuTauxVente;
    }

    public BigDecimal getNuTauxTrf() {
        return nuTauxTrf;
    }

    public void setNuTauxTrf(BigDecimal nuTauxTrf) {
        this.nuTauxTrf = nuTauxTrf;
    }

    public BigDecimal getNuTauxChange() {
        return nuTauxChange;
    }

    public void setNuTauxChange(BigDecimal nuTauxChange) {
        this.nuTauxChange = nuTauxChange;
    }

    public BigDecimal getNuTauxAchat() {
        return nuTauxAchat;
    }

    public void setNuTauxAchat(BigDecimal nuTauxAchat) {
        this.nuTauxAchat = nuTauxAchat;
    }

    public Long getNuIdMouvement() {
        return nuIdMouvement;
    }

    public void setNuIdMouvement(Long nuIdMouvement) {
        this.nuIdMouvement = nuIdMouvement;
    }

    public String getNuIdDevise() {
        return nuIdDevise;
    }

    public void setNuIdDevise(String nuIdDevise) {
        this.nuIdDevise = nuIdDevise;
    }

    public Date getDaDateOperation() {
        return daDateOperation;
    }

    public void setDaDateOperation(Date daDateOperation) {
        this.daDateOperation = daDateOperation;
    }

    public String getChReference() {
        return chReference;
    }

    public void setChReference(String chReference) {
        this.chReference = chReference;
    }

    public String getChLibInterne() {
        return chLibInterne;
    }

    public void setChLibInterne(String chLibInterne) {
        this.chLibInterne = chLibInterne;
    }

    public String getChDescription() {
        return chDescription;
    }

    public void setChDescription(String chDescription) {
        this.chDescription = chDescription;
    }

}