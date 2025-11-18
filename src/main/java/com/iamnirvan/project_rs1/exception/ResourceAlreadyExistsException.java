package com.iamnirvan.project_rs1.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when attempting to create a resource that already exists.
 * Returns HTTP 409 status code.
 */
public class ResourceAlreadyExistsException extends BaseException {
    private static final String ERROR_CODE = "RESOURCE_ALREADY_EXISTS";

    public ResourceAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT, ERROR_CODE);
    }

    public ResourceAlreadyExistsException(String message, Throwable cause) {
        super(message, cause, HttpStatus.CONFLICT, ERROR_CODE);
    }

    public ResourceAlreadyExistsException(String resourceName, String identifier) {
        super(String.format("%s with %s already exists", resourceName, identifier),
                HttpStatus.CONFLICT, ERROR_CODE);
    }
}

