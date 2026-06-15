package com.chubb.assessment.api.dto.response;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Policy region as presented to the frontend (AC4). Serializes to the
 * human-readable display name (e.g. "Singapore") rather than the source code.
 */
public enum Region {

    SINGAPORE("Singapore"),
    HONG_KONG("Hong Kong"),
    AUSTRALIA("Australia"),
    INDIA("India"),
    JAPAN("Japan");

    private final String displayName;

    Region(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }
}
