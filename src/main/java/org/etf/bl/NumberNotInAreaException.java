package org.etf.bl;

/**
 * Exception thrown when a number is not in the required area/range.
 * This exception is used when a value is outside the allowed bounds for certain operations.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

public class NumberNotInAreaException extends RuntimeException {

    /**
     * Constructs a new NumberNotInAreaException with a default message.
     */

    public NumberNotInAreaException() {
        super("Number is not in the required area");
    }

    /**
     * Constructs a new NumberNotInAreaException with a custom message.
     *
     * @param message the detail message
     */

    public NumberNotInAreaException(String message) {
        super(message);
    }
}