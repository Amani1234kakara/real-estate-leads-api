package com.amani.real_estate_leads_api.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum LeadSource {
    WEBSITE("website"),
    INSTAGRAM("instagram"),
    FACEBOOK("facebook"),
    PHONE("phone"),
    REFERRAL("referral");

    private final String value;

    LeadSource(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static LeadSource fromValue(String text) {
        if (text == null) return null;
        for (LeadSource s : values()) {
            if (s.value.equalsIgnoreCase(text.trim())) return s;
        }
        throw new IllegalArgumentException("Invalid source: " + text);
    }
}