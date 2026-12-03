package com.amani.real_estate_leads_api.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.EnumSet;
import java.util.Set;

public enum LeadStatus {
    NEW("new"),
    CONTACTED("contacted"),
    QUALIFIED("qualified"),
    CLOSED_WON("closed_won"),
    CLOSED_LOST("closed_lost");

    private final String value;

    LeadStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static LeadStatus fromValue(String text) {
        if (text == null) return null;
        for (LeadStatus s : values()) {
            if (s.value.equalsIgnoreCase(text.trim())) return s;
        }
        throw new IllegalArgumentException("Invalid status: " + text);
    }


    public Set<LeadStatus> allowedNext() {
        return switch (this) {
            case NEW        -> EnumSet.of(CONTACTED, CLOSED_LOST);
            case CONTACTED  -> EnumSet.of(QUALIFIED, CLOSED_LOST);
            case QUALIFIED  -> EnumSet.of(CLOSED_WON, CLOSED_LOST);
            case CLOSED_WON, CLOSED_LOST -> EnumSet.noneOf(LeadStatus.class);
        };
    }

    public boolean canMoveTo(LeadStatus next) {
        return allowedNext().contains(next);
    }
}