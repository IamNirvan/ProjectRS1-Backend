package com.iamnirvan.project_rs1.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a requested resource is not found.
 * Returns HTTP 404 status code.
 */
public class ResourceNotFoundException extends BaseException {
    private static final String ERROR_CODE = "RESOURCE_NOT_FOUND";

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, ERROR_CODE);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause, HttpStatus.NOT_FOUND, ERROR_CODE);
    }

    public ResourceNotFoundException(String resourceName, String identifier) {
        super(String.format("%s with %s not found", resourceName, identifier),
                HttpStatus.NOT_FOUND, ERROR_CODE);
    }
}

