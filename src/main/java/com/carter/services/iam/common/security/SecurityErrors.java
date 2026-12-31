package com.carter.services.iam.common.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Writes sanitized RFC 7807 Problem Details responses without exposing internal state.
 *
 * @author Rahul-Binu
 */
@Component
@RequiredArgsConstructor
public class SecurityErrors {

    private final ObjectMapper objectMapper;

    /**
     * Writes a Problem Details JSON body to the response.
     *
     * @param request  the incoming request (used for correlation id)
     * @param response the response to write to
     * @param status   HTTP status code
     * @param code     stable machine-readable error code
     * @param detail   safe human-readable message
     */
    public void write(HttpServletRequest request, HttpServletResponse response,
                      int status, String code, String detail) throws IOException {

        response.setStatus(status);
        response.setContentType("application/problem+json");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("type", "https://carter.dev/errors/" + code.toLowerCase().replace('_', '-'));
        body.put("title", code);
        body.put("status", status);
        body.put("detail", detail);
        body.put("correlationId", UUID.randomUUID().toString());

        // Attach validation field errors if present
        Object fields = request.getAttribute("IAM_VALIDATION_FIELDS");
        if (fields != null) {
            body.put("fields", fields);
        }

        objectMapper.writeValue(response.getWriter(), body);
    }
}   