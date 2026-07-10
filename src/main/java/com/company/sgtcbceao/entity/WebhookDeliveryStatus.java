package com.company.sgtcbceao.entity;


import io.jmix.core.metamodel.datatype.EnumClass;

public enum WebhookDeliveryStatus implements EnumClass<String> {

    LIVRE("LIVRE"),
    ECHEC("ECHEC"),
    EN_ATTENTE("EN_ATTENTE"),
    ECHEC_TOTAL("ECHEC_TOTAL");

    private final String id;

    WebhookDeliveryStatus(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    public static WebhookDeliveryStatus fromId(String id) {
        for (WebhookDeliveryStatus status : values()) {
            if (status.getId().equals(id)) {
                return status;
            }
        }
        return null;
    }
}