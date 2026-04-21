package org.etf.bl;

/**
 * Exception thrown when an unsupported operation is attempted.
 * This exception is thrown when an invalid operator or action is provided.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

public class NotSupportedOperationException extends RuntimeException {

    /**
     * Constructs a new NotSupportedOperationException with a default message.
     */

    public NotSupportedOperationException() {
        super("Operation is not supported");
    }

    /**
     * Constructs a new NotSupportedOperationException with a custom message.
     *
     * @param message the detail message
     */

    public NotSupportedOperationException(String message) {
        super(message);
    }
}