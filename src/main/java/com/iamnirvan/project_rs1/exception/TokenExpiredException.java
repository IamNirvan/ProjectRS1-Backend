package com.iamnirvan.project_rs1.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a token (refresh token, access token, etc.) has expired.
 * Returns HTTP 401 status code.
 */
public class TokenExpiredException extends BaseException {
    private static final String ERROR_CODE = "TOKEN_EXPIRED";

    public TokenExpiredException(String message) {
        super(message, HttpStatus.UNAUTHORIZED, ERROR_CODE);
    }

    public TokenExpiredException(String message, Throwable cause) {
        super(message, cause, HttpStatus.UNAUTHORIZED, ERROR_CODE);
    }
}

