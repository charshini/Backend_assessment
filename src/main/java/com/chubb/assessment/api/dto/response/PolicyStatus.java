package com.chubb.assessment.api.dto.response;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Policy status as presented to the frontend (AC3). Serializes to the
 * title-case display value (e.g. "Active") rather than the source code.
 */
public enum PolicyStatus {

    ACTIVE("Active"),
    LAPSED("Lapsed"),
    CANCELLED("Cancelled"),
    EXPIRED("Expired"),
    PENDING("Pending");

    private final String displayName;

    PolicyStatus(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }
}
