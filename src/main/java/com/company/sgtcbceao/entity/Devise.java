package com.company.sgtcbceao.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

@JmixEntity
@Entity(name = "tauxchange_Devise")
@Table(name = "TAUXCHANGE_DEVISE", uniqueConstraints = {
        @UniqueConstraint(name = "TAUXCHANGE_DEVISE_UNIQ_CODE", columnNames = {"CODE"})
})
public class Devise {

    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    @InstanceName
    @NotNull
    @Column(name = "CODE", nullable = false, length = 3)
    private String code;

    @Column(name = "LIBELLE", length = 100)
    private String libelle;

    @Column(name = "ACTIF")
    private Boolean actif = true;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }
}
