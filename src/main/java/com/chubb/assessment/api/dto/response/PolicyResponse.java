package com.chubb.assessment.api.dto.response;

import java.time.LocalDate;

/**
 * A single policy as presented on the dashboard (AC1, AC3-AC5).
 *
 * @param policyNumber   unique policy identifier
 * @param holderName     name of the policy holder
 * @param region         region display name (AC4)
 * @param status         status display value (AC3)
 * @param premium        premium amount and currency (AC1)
 * @param startDate      policy start/effective date
 * @param endDate        policy end/expiry date
 * @param isExpiringSoon true when the end date is within 30 days from today (AC5)
 */
public record PolicyResponse(
        String policyNumber,
        String holderName,
        Region region,
        PolicyStatus status,
        PremiumResponse premium,
        LocalDate startDate,
        LocalDate endDate,
        boolean isExpiringSoon) {
}
