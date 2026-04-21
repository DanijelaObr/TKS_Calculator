package org.etf.bl;

/**
 * A basic calculator class that performs arithmetic operations.
 * Maintains a current value and performs operations on it.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */
public class Calculator {

    /**
     * The current value stored in the calculator.
     * Initial value is 0.0.
     */

    private Double currentValue;

    /**
     * Constructs a new Calculator with initial value of 0.0.
     */

    public Calculator() {
        this.currentValue = 0.0;
    }

    /**
     * Gets the current value of the calculator.
     *
     * @return the current value
     */

    public Double getCurrentValue() {
        return currentValue;
    }

    /**
     * Sets the current value of the calculator.
     *
     * @param currentValue the new current value
     */

    public void setCurrentValue(Double currentValue) {
        this.currentValue = currentValue;
    }

    /**
     * Performs a calculation based on the given operator.
     * The operation is: currentValue (operator) value
     * The result is stored back in currentValue.
     *
     * @param value the second operand for the operation
     * @param operator the operation to perform (+, -, *, /)
     * @throws DivisionByZeroException if attempting to divide by zero
     * @throws NotSupportedOperationException if operator is not supported
     */

    public void calculate(Double value, char operator) {
        switch (operator) {
            case '+':
                currentValue = currentValue + value;
                break;
            case '-':
                currentValue = currentValue - value;
                break;
            case '*':
                currentValue = currentValue * value;
                break;
            case '/':
                if (value == 0.0) {
                    throw new DivisionByZeroException("Cannot divide by zero");
                }
                currentValue = currentValue / value;
                break;
            default:
                throw new NotSupportedOperationException("Operator '" + operator + "' is not supported");
        }
    }
}