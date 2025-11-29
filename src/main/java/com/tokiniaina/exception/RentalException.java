package com.tokiniaina.exception;

/**
 * Base exception for all rental-related errors.
 */
public class RentalException extends Exception {

    /**
     * Constructs a new RentalException with the specified detail message.
     *
     * @param message the detail message
     */
    public RentalException(String message) {
        super(message);
    }

    /**
     * Constructs a new RentalException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
    public RentalException(String message, Throwable cause) {
        super(message, cause);
    }
}
