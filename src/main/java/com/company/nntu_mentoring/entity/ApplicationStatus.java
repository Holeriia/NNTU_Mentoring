package com.company.nntu_mentoring.entity;

import io.jmix.core.metamodel.datatype.EnumClass;
import org.springframework.lang.Nullable;


public enum ApplicationStatus implements EnumClass<String> {

    SUBMITTED("S"),
    CLARIFICATION("C"),
    ACCEPTED("A"),
    REJECTED("R"),
    AUTO_REJECTED("AR");

    private final String id;

    ApplicationStatus(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static ApplicationStatus fromId(String id) {
        for (ApplicationStatus at : ApplicationStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}