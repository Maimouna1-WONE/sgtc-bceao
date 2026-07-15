package com.company.sgtcbceao.entity;

import io.jmix.core.metamodel.datatype.EnumClass;
import org.springframework.lang.Nullable;

public enum StatutSaisie implements EnumClass<String> {

    BROUILLON("BROUILLON"),
    VALIDE("VALIDE"),
    CLOTURE("CLOTURE");

    private final String id;

    StatutSaisie(String value) {
        this.id = value;
    }

    @Override
    public String getId() {
        return id;
    }

    @Nullable
    public static StatutSaisie fromId(String id) {
        for (StatutSaisie statut : StatutSaisie.values()) {
            if (statut.getId().equals(id)) {
                return statut;
            }
        }
        return null;
    }
}
