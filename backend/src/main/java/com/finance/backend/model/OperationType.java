package com.finance.backend.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OperationType {
    INCOME("Доход"),
    EXPENSE("Расход");

    private final String displayName;

    OperationType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @JsonCreator
    public static OperationType fromString(String value) {
        if (value == null) return null;
        for (OperationType type : OperationType.values()) {
            if (type.name().equalsIgnoreCase(value) || type.getDisplayName().equalsIgnoreCase(value)) {
                return type;
            }
        }
        return null;
    }

    @JsonValue
    public String toValue() {
        return name();
    }

    @Override
    public String toString() {
        return displayName;
    }
}
