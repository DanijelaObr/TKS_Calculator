package org.etf.bl;

/**
 * An advanced calculator class that extends basic Calculator functionality.
 * Provides additional operations including power, factorial, and number characteristics.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

public class CalculatorAdvanced extends Calculator {

    /**
     * Constructs a new CalculatorAdvanced with initial value of 0.0.
     */

    public CalculatorAdvanced() {
        super();
    }

    /**
     * Performs advanced calculations based on the given action.
     * For digit actions (0-9): calculates currentValue raised to the power of action.
     * For '!' action: calculates factorial of the integer part of currentValue.
     *
     * @param action the action to perform (0-9 for power and ! for factorial)
     * @throws NotSupportedOperationException if action is not supported
     * @throws NumberNotInAreaException if currentValue is not in valid range for factorial
     */

    public void calculateAdvanced(char action) {
        if (action >= '0' && action <= '9') {
            // Power operation
            int power = Character.getNumericValue(action);
            int base = getCurrentValue().intValue();
            setCurrentValue(calculatePower(base, power));
        } else if (action == '!') {
            // Factorial operation
            int number = getCurrentValue().intValue();
            if (number < 0 || number > 10) {
                throw new NumberNotInAreaException("Factorial is only supported for numbers in range [0, 10]");
            }
            setCurrentValue((double) calculateFactorial(number));
        } else {
            throw new NotSupportedOperationException("Action '" + action + "' is not supported");
        }
    }

    /**
     * Calculates the power of a number (base^exponent).
     * Implementation without using Math.pow().
     *
     * @param base the base number
     * @param exponent the exponent
     * @return the result of base raised to exponent
     */

    private double calculatePower(int base, int exponent) {
        if (exponent == 0) {
            return 1.0;
        }

        double result = 1.0;

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }

        return result;
    }

    /**
     * Calculates the factorial of a number.
     * Factorial of n is n! = n * (n-1) * (n-2) * ... * 1
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     */

    private int calculateFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    /**
     * Checks if the current value has a specific characteristic.
     * 'A' checks if the number is an Armstrong number.
     * 'P' checks if the number is a Perfect number.
     *
     * @param value the characteristic to check ('A' for Armstrong, 'P' for Perfect)
     * @return true if the number has the characteristic, false otherwise
     * @throws NotSupportedOperationException if value is not 'A' or 'P'
     * @throws NumberNotInAreaException if currentValue is less than 1
     */

    public Boolean hasCharacteristic(char value) {
        int number = getCurrentValue().intValue();

        if (number < 1) {
            throw new NumberNotInAreaException("Number must be greater than or equal to 1");
        }

        if (value == 'A') {
            return isArmstrongNumber(number);
        } else if (value == 'P') {
            return isPerfectNumber(number);
        } else {
            throw new NotSupportedOperationException("Characteristic '" + value + "' is not supported");
        }
    }

    /**
     * Checks if a number is an Armstrong number.
     * An Armstrong number is a number that is equal to the sum of its digits
     * each raised to the power of the number of digits.
     * Example: 153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153
     *
     * @param number the number to check
     * @return true if the number is an Armstrong number, false otherwise
     */

    private boolean isArmstrongNumber(int number) {
        int originalNumber = number;
        int numberOfDigits = String.valueOf(number).length();
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += (int) calculatePower(digit, numberOfDigits);
            number /= 10;
        }

        return sum == originalNumber;
    }

    /**
     * Checks if a number is a Perfect number.
     * A perfect number is a positive integer that is equal to the sum of its
     * positive divisors, excluding the number itself.
     * Example: 6 = 1 + 2 + 3, 28 = 1 + 2 + 4 + 7 + 14
     *
     * @param number the number to check
     * @return true if the number is a Perfect number, false otherwise
     */

    private boolean isPerfectNumber(int number) {
        int sum = 0;

        // Find all divisors (excluding the number itself)
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        return sum == number;
    }
}