package com.company.nntu_mentoring.entity;

import io.jmix.core.metamodel.datatype.EnumClass;
import org.springframework.lang.Nullable;


public enum ProcessDirection implements EnumClass<String> {

    EXECUTOR_TO_MENTOR("EM"),
    MENTOR_TO_EXECUTOR("ME");

    private final String id;

    ProcessDirection(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static ProcessDirection fromId(String id) {
        for (ProcessDirection at : ProcessDirection.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}