package com.swd392.swd_assignment.dto;

import java.time.Instant;

/**
 * Uniform error response returned by {@link com.swd392.swd_assignment.exception.GlobalExceptionHandler}.
 * Never contains stack traces, passwords, or database URLs.
 */
public record ErrorResponse(
        String timestamp,
        int status,
        String error,
        String message,
        String path
) {
    /** Convenience factory that sets the timestamp automatically. */
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(Instant.now().toString(), status, error, message, path);
    }
}
