package com.iamnirvan.project_rs1.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when authentication process fails.
 * Returns HTTP 401 status code.
 */
public class AuthenticationFailedException extends BaseException {
    private static final String ERROR_CODE = "AUTHENTICATION_FAILED";

    public AuthenticationFailedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED, ERROR_CODE);
    }

    public AuthenticationFailedException(String message, Throwable cause) {
        super(message, cause, HttpStatus.UNAUTHORIZED, ERROR_CODE);
    }
}

