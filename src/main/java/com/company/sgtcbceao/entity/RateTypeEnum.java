package com.company.sgtcbceao.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;

public enum RateTypeEnum implements EnumClass<String> {

    BUYRATE("A"),
    SELLRATE("B"),
    TRANSFERBUYRATE("C"),
    TRANSFERSELLRATE("D"),
    FIXINGRATE("E"),
    INVERSERATE("F");

    private final String id;

    RateTypeEnum(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static RateTypeEnum fromId(String id) {
        for (RateTypeEnum at : RateTypeEnum.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}