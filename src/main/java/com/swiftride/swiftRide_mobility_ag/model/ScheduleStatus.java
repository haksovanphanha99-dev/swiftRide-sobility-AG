package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ScheduleStatus {
    OPEN("open"),
    PAUSED("paused");

    private final String label;

    ScheduleStatus(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static ScheduleStatus fromLabel(String value) {
        for (ScheduleStatus status : values()) {
            if (status.label.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown schedule status: " + value);
    }
}