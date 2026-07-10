package com.company.sgtcbceao.entity;


import io.jmix.core.metamodel.datatype.EnumClass;
public enum SubscriberStatus implements EnumClass<String> {
    ACTIF("ACTIF"),
    INACTIF("INACTIF");

    private final String id;

    SubscriberStatus(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    public static SubscriberStatus fromId(String id) {
        for (SubscriberStatus status : values()) {
            if (status.getId().equals(id)) {
                return status;
            }
        }
        return null;
    }
}