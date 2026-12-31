package com.carter.services.iam.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Carries bounded public error information without serializing sensitive causes.
 *
 * @author Rahul-Binu
 */
public class IamException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final HttpStatus status;
    private final String errorCode;

    /**
     * Constructs a sanitized, client-visible application failure.
     *
     * @param status      the appropriate HTTP status
     * @param errorCode   a stable machine-readable code
     * @param safeMessage a message that contains no security state or credentials
     */
    public IamException(HttpStatus status, String errorCode, String safeMessage) {
        super(safeMessage);
        this.status = status;
        this.errorCode = errorCode;
    }

    public HttpStatus getStatus() { return status; }
    public String getErrorCode() { return errorCode; }

    public static IamException notFound() {
        return new IamException(HttpStatus.NOT_FOUND, "IAM_NOT_FOUND",
                "The requested resource was not found.");
    }

    public static IamException conflict() {
        return new IamException(HttpStatus.CONFLICT, "IAM_CONFLICT",
                "The requested change conflicts with existing state.");
    }

    public static IamException invalid(String message) {
        return new IamException(HttpStatus.BAD_REQUEST, "IAM_INVALID_INPUT", message);
    }

    public static IamException unavailable() {
        return new IamException(HttpStatus.SERVICE_UNAVAILABLE, "IAM_SECURITY_UNAVAILABLE",
                "Security validation is temporarily unavailable.");
    }

    public static IamException denied() {
        return new IamException(HttpStatus.FORBIDDEN, "IAM_ACCESS_DENIED",
                "You are not authorized to perform this operation.");
    }

    public static IamException rateLimited() {
        return new IamException(HttpStatus.TOO_MANY_REQUESTS, "IAM_RATE_LIMIT",
                "Too many authentication attempts. Try again later.");
    }
}