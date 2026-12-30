package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RouteStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive");

    private final String label;

    RouteStatus(String label) {
        this.label = label;
    }

    // Sent to the frontend as "Active" / "Inactive"
    @JsonValue
    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static RouteStatus fromLabel(String value) {
        for (RouteStatus status : values()) {
            if (status.label.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown route status: " + value);
    }
}