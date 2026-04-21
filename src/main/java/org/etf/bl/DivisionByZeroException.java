package org.etf.bl;

/**
 * Exception thrown when attempting to divide by zero.
 * This is a custom runtime exception for calculator operations.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

public class DivisionByZeroException extends RuntimeException {

    /**
     * Constructs a new DivisionByZeroException with a default message.
     */

    public DivisionByZeroException() {
        super("Division by zero is not allowed");
    }

    /**
     * Constructs a new DivisionByZeroException with a custom message.
     *
     * @param message the detail message
     */

    public DivisionByZeroException(String message) {
        super(message);
    }
}