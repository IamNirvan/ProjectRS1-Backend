package com.iamnirvan.project_rs1.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when the client request is invalid or malformed.
 * Returns HTTP 400 status code.
 */
public class BadRequestException extends BaseException {
    private static final String ERROR_CODE = "BAD_REQUEST";

    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST, ERROR_CODE);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause, HttpStatus.BAD_REQUEST, ERROR_CODE);
    }
}

