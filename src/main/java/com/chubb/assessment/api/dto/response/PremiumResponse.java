package com.chubb.assessment.api.dto.response;

import java.math.BigDecimal;

/**
 * Policy premium as amount plus ISO-4217 currency code (AC1). The frontend
 * composes the display string from these fields.
 *
 * @param currency ISO-4217 currency code (e.g. "SGD")
 * @param amount   premium amount in the given currency
 */
public record PremiumResponse(String currency, BigDecimal amount) {
}
