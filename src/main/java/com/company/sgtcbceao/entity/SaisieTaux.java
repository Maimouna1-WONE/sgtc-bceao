package com.company.sgtcbceao.entity;

import bceao.comp.jmix.entitylifecycle.core.entity.lifecycle.EntityLifeCycle;
import bceao.comp.jmix.entitylifecycle.core.entity.lifecycle.EntityLifeCycleInstance;
import bceao.comp.jmix.entitylifecycle.core.entity.state.State;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Entity(name = "tauxchange_SaisieTaux")
@Table(name = "TAUXCHANGE_SAISIE_TAUX")
public class SaisieTaux implements EntityLifeCycleInstance {

    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEVISE_REFERENCE_ID")
    private Devise deviseReference;

    @InstanceName
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "DEVISE_ID", nullable = false)
    private Devise devise;

    @NotNull
    @Transient
    @JmixProperty
    private String typeSaisie = TypeSaisie.DATE_UNIQUE.getId();

    @Column(name = "DATE_VALEUR", nullable = false)
    private LocalDate dateValeur;

    @Transient
    @JmixProperty
    private LocalDate dateDebut;

    @Transient
    @JmixProperty
    private LocalDate dateFin;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Column(name = "TAUX_ACHAT")
    private Double tauxAchat;

    @Column(name = "TAUX_VENTE")
    private Double tauxVente;

    @Column(name = "TAUX_TRANSFERT_ACHAT")
    private Double tauxTransfertAchat;

    @Column(name = "TAUX_TRANSFERT_VENTE")
    private Double tauxTransfertVente;

    @Column(name = "FIXING")
    private Double fixing;

    @Column(name = "INVERSE")
    private Double inverse;

    @Column(name = "DATE_VALIDATION")
    private LocalDateTime dateValidation;

    @Column(name = "VALIDER_PAR")
    private String validerPar;

    @Column(name = "MOTIF_REJET")
    private String motifRejet;

    @JoinColumn(name = "CH_CODE_ETAT", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private State state;

    @JoinColumn(name = "CH_CODE_WORKFLOW", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private EntityLifeCycle entityLifeCycle;

    public void setInverse(Double inverse) {
        this.inverse = inverse;
    }

    public Double getInverse() {
        return inverse;
    }

    public void setFixing(Double fixing) {
        this.fixing = fixing;
    }

    public Double getFixing() {
        return fixing;
    }

    public void setTauxTransfertVente(Double tauxTransfertVente) {
        this.tauxTransfertVente = tauxTransfertVente;
    }

    public Double getTauxTransfertVente() {
        return tauxTransfertVente;
    }

    public void setTauxTransfertAchat(Double tauxTransfertAchat) {
        this.tauxTransfertAchat = tauxTransfertAchat;
    }

    public Double getTauxTransfertAchat() {
        return tauxTransfertAchat;
    }

    public void setTauxVente(Double tauxVente) {
        this.tauxVente = tauxVente;
    }

    public Double getTauxVente() {
        return tauxVente;
    }

    public void setTauxAchat(Double tauxAchat) {
        this.tauxAchat = tauxAchat;
    }

    public Double getTauxAchat() {
        return tauxAchat;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Devise getDevise() {
        return devise;
    }

    public void setDevise(Devise devise) {
        this.devise = devise;
    }

    public Devise getDeviseReference() {
        return deviseReference;
    }

    public void setDeviseReference(Devise deviseReference) {
        this.deviseReference = deviseReference;
    }

    public TypeSaisie getTypeSaisie() {
        return typeSaisie == null ? null : TypeSaisie.fromId(typeSaisie);
    }

    public void setTypeSaisie(TypeSaisie typeSaisie) {
        this.typeSaisie = typeSaisie == null ? null : typeSaisie.getId();
    }

    public LocalDate getDateValeur() {
        return dateValeur;
    }

    public void setDateValeur(LocalDate dateValeur) {
        this.dateValeur = dateValeur;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public String getValiderPar() {
        return validerPar;
    }

    public void setValiderPar(String validerPar) {
        this.validerPar = validerPar;
    }
}
