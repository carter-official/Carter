package com.carter.services.iam.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.carter.services.iam.common.security.SecurityErrors;

import java.io.IOException;
import java.util.Map;

/**
 * Maps IAM controller failures to sanitized Problem Details without changing
 * standard OAuth endpoint responses.
 *
 * @author Rahul-Binu
 */
@RestControllerAdvice(basePackages = "com.carter.services.iam.controller")
@RequiredArgsConstructor
@Slf4j
public class IamExceptionHandler {

    private final SecurityErrors errors;

    /** Preserves application error categories without exposing persistence state. */
    @ExceptionHandler(IamException.class)
    public void application(IamException exception,
                            HttpServletRequest request,
                            HttpServletResponse response) throws IOException {
        log.warn("IAM application error: code={}, status={}", exception.getErrorCode(), exception.getStatus().value());
        errors.write(request, response,
                exception.getStatus().value(),
                exception.getErrorCode(),
                exception.getMessage());
    }

    /** Returns generic authentication failure for invalid or revoked identity. */
//    @ExceptionHandler(AuthenticationException.class)
//    public void authentication(HttpServletRequest request,
//                               HttpServletResponse response) throws IOException {
//        errors.write(request, response, 401, "IAM_AUTHENTICATION_FAILED",
//                "Authentication is invalid or no longer active.");
//    }
//
//    /** Uses 403 only when an authenticated identity lacks authorization. */
//    @ExceptionHandler(AccessDeniedException.class)
//    public void denied(HttpServletRequest request,
//                       HttpServletResponse response) throws IOException {
//        errors.write(request, response, 403, "IAM_ACCESS_DENIED",
//                "You are not authorized to perform this operation.");
//    }

    /** Rejects malformed inputs without reflecting sensitive rejected values. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public void fields(MethodArgumentNotValidException exception,
                       HttpServletRequest request,
                       HttpServletResponse response) throws IOException {
        request.setAttribute("IAM_VALIDATION_FIELDS",
                exception.getBindingResult().getFieldErrors().stream()
                        .map(error -> Map.of(
                                "field", error.getField() == null ? "unknown" : error.getField(),
                                "constraint", error.getCode() == null ? "invalid" : error.getCode()))
                        .distinct()
                        .toList());
        errors.write(request, response, 400, "IAM_INVALID_INPUT",
                "One or more fields violate the documented validation constraints.");
    }

    /** Rejects malformed inputs without copying rejected values into the error response. */
    @ExceptionHandler({ConstraintViolationException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class})
    public void validation(HttpServletRequest request,
                           HttpServletResponse response) throws IOException {
        errors.write(request, response, 400, "IAM_INVALID_INPUT",
                "One or more request fields are invalid. Check the documented field constraints.");
    }

    /** Reports duplicate relationships and optimistic races as a bounded conflict. */
    @ExceptionHandler({DataIntegrityViolationException.class,
            ObjectOptimisticLockingFailureException.class})
    public void conflict(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {
        errors.write(request, response, 409, "IAM_CONFLICT",
                "The requested change conflicts with existing state.");
    }

    /** Fails closed when current security state cannot be established. */
    @ExceptionHandler(DataAccessException.class)
    public void database(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {
        errors.write(request, response, 503, "IAM_SECURITY_UNAVAILABLE",
                "Security validation is temporarily unavailable.");
    }

    /** Logs only the exception class, never exception payloads or request bodies. */
    @ExceptionHandler(Exception.class)
    public void unexpected(Exception exception,
                           HttpServletRequest request,
                           HttpServletResponse response) throws IOException {
        log.error("IAM request failed. exceptionType={}", exception.getClass().getSimpleName());
        errors.write(request, response, 500, "IAM_INTERNAL_ERROR",
                "The request could not be completed.");
    }
}   