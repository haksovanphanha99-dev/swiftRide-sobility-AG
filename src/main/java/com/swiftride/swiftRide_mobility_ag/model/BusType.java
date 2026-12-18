package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum BusType {
    STANDARD("Standard"),
    PREMIUM("Premium");

    private final String label;

    BusType(String label) { this.label = label; }

    @JsonValue
    public String label() { return label; }

    @JsonCreator
    public static BusType fromLabel(String value) {
        for (BusType t : values()) {
            if (t.label.equalsIgnoreCase(value) || t.name().equalsIgnoreCase(value)) return t;
        }
        throw new IllegalArgumentException("Unknown bus type: " + value);
    }
}