package com.company.sgtcbceao.entity;

import io.jmix.core.metamodel.datatype.EnumClass;
import org.springframework.lang.Nullable;

public enum TypeSaisie implements EnumClass<String> {

    DATE_UNIQUE("DATE_UNIQUE"),
    FOURCHETTE("FOURCHETTE");

    private final String id;

    TypeSaisie(String value) {
        this.id = value;
    }

    @Override
    public String getId() {
        return id;
    }

    @Nullable
    public static TypeSaisie fromId(String id) {
        for (TypeSaisie type : TypeSaisie.values()) {
            if (type.getId().equals(id)) {
                return type;
            }
        }
        return null;
    }
}
