package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum BusType {
    STANDARD("Standard"),
    PREMIUM("Premium"),
    EXPRESS("Express");

    private final String label;

    BusType(String label) { this.label = label; }

    @JsonValue
    public String getLabel() { return label; }

    @JsonCreator
    public static BusType from(String value) {
        for (BusType t : values()) {
            if (t.label.equalsIgnoreCase(value) || t.name().equalsIgnoreCase(value)) return t;
        }
        throw new IllegalArgumentException("Unknown bus type: " + value);
    }
}