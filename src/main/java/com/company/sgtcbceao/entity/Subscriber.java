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

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "SUBSCRIBER")
@Entity
public class Subscriber {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "APPLICATION_NAME")
    private String applicationName;

    @Column(name = "URL_APPLICATION")
    private String applicationUrl;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY")
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE")
    private OffsetDateTime lastModifiedDate;

    @Column(name = "JETON_AUTH")
    private String token;

    @Column(name = "DATE_INSCRIPTION")
    private LocalDateTime inscriptionDate;

    public String getSubscriberStatus() {
        return subscriberStatus;
    }

    public void setSubscriberStatus(String subscriberStatus) {
        this.subscriberStatus = subscriberStatus;
    }

    @Column(name = "SUBSCRIBER_STATUS")
    private String subscriberStatus;

//    @JoinColumn(name = "CH_CODE_ETAT", nullable = false)
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    private State state;
//
//    @JoinColumn(name = "CH_CODE_WORKFLOW", nullable = false)
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    private EntityLifeCycle entityLifeCycle;

    @CreatedBy
    @Column(name = "CREATED_BY")
    private String createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE")
    private OffsetDateTime createdDate;

    public LocalDateTime getInscriptionDate() {
        return inscriptionDate;
    }

    public void setInscriptionDate(LocalDateTime inscriptionDate) {
        this.inscriptionDate = inscriptionDate;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getApplicationUrl() {
        return applicationUrl;
    }

    public void setApplicationUrl(String applicationUrl) {
        this.applicationUrl = applicationUrl;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String application_name) {
        this.applicationName = application_name;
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

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

//    public void setEntityLifeCycle(EntityLifeCycle entityLifeCycle) {
//        this.entityLifeCycle = entityLifeCycle;
//    }
//
//    public EntityLifeCycle getEntityLifeCycle() {
//        return entityLifeCycle;
//    }
//
//    public void setState(State state) {
//        this.state = state;
//    }
//
//    public State getState() {
//        return state;
//    }
}