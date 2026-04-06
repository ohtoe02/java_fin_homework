package com.finance.backend.model;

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

    @Override
    public String toString() {
        return displayName;
    }
}
