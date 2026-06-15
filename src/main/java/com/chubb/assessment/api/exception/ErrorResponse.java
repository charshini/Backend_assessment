package com.chubb.assessment.api.exception;

import java.time.OffsetDateTime;

/**
 * Standard error payload (AC6). Carries a readable message and never exposes
 * internal stack traces or implementation details.
 *
 * @param timestamp when the error occurred
 * @param status    HTTP status code
 * @param error     short HTTP status reason phrase
 * @param message   human-readable, safe-to-display error message
 * @param path      request path that produced the error
 */
public record ErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String error,
        String message,
        String path) {
}
