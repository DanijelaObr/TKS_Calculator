package org.etf.bl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Calculator.
 * Contains unit tests for basic calculator operations.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

class CalculatorTest {

    private Calculator calculator;

    /**
     * Sets up a fresh Calculator instance before each test.
     */

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    /**
     * Tests that the constructor initializes currentValue to 0.0.
     */

    @Test
    void testConstructorInitializesCurrentValueToZero() {
        assertThat(calculator.getCurrentValue(), is(equalTo(0.0)));
    }

    /**
     * Tests the getter for currentValue.
     */

    @Test
    void testGetCurrentValue() {
        calculator.setCurrentValue(5.0);
        assertThat(calculator.getCurrentValue(), is(equalTo(5.0)));
    }

    /**
     * Tests the setter for currentValue.
     */

    @Test
    void testSetCurrentValue() {
        calculator.setCurrentValue(10.5);
        assertThat(calculator.getCurrentValue(), is(equalTo(10.5)));
    }

    /**
     * Tests addition operation with multiple values.
     *
     * @param initial the initial value
     * @param operand the value to add
     * @param expected the expected result
     */

    @ParameterizedTest
    @CsvSource({
            "0.0, 5.0, 5.0",
            "10.0, 3.0, 13.0",
            "-5.0, 5.0, 0.0",
            "2.5, 2.5, 5.0",
            "100.0, -50.0, 50.0"
    })
    void testAddition(Double initial, Double operand, Double expected) {
        calculator.setCurrentValue(initial);
        calculator.calculate(operand, '+');
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests subtraction operation with multiple values.
     *
     * @param initial the initial value
     * @param operand the value to subtract
     * @param expected the expected result
     */

    @ParameterizedTest
    @CsvSource({
            "10.0, 5.0, 5.0",
            "0.0, 3.0, -3.0",
            "-5.0, 5.0, -10.0",
            "7.5, 2.5, 5.0",
            "100.0, 150.0, -50.0"
    })
    void testSubtraction(Double initial, Double operand, Double expected) {
        calculator.setCurrentValue(initial);
        calculator.calculate(operand, '-');
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests multiplication operation with multiple values.
     *
     * @param initial the initial value
     * @param operand the value to multiply by
     * @param expected the expected result
     */

    @ParameterizedTest
    @CsvSource({
            "5.0, 2.0, 10.0",
            "0.0, 5.0, 0.0",
            "-5.0, 3.0, -15.0",
            "2.5, 4.0, 10.0",
            "-2.0, -3.0, 6.0"
    })
    void testMultiplication(Double initial, Double operand, Double expected) {
        calculator.setCurrentValue(initial);
        calculator.calculate(operand, '*');
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests division operation with multiple values.
     *
     * @param initial the initial value
     * @param operand the value to divide by
     * @param expected the expected result
     */

    @ParameterizedTest
    @CsvSource({
            "10.0, 2.0, 5.0",
            "15.0, 3.0, 5.0",
            "-10.0, 2.0, -5.0",
            "7.5, 2.5, 3.0",
            "100.0, 4.0, 25.0"
    })
    void testDivision(Double initial, Double operand, Double expected) {
        calculator.setCurrentValue(initial);
        calculator.calculate(operand, '/');
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests that division by zero throws DivisionByZeroException.
     */

    @Test
    void testDivisionByZeroThrowsException() {
        calculator.setCurrentValue(10.0);

        DivisionByZeroException exception = assertThrows(
                DivisionByZeroException.class,
                () -> calculator.calculate(0.0, '/')
        );

        assertThat(exception.getMessage(), containsString("zero"));
    }

    /**
     * Tests that unsupported operators throw NotSupportedOperationException.
     *
     * @param operator the unsupported operator
     */

    @ParameterizedTest
    @ValueSource(chars = {'%', '^', '&', '#', '@', 'a', 'Z', '5'})
    void testUnsupportedOperatorThrowsException(char operator) {
        calculator.setCurrentValue(5.0);

        NotSupportedOperationException exception = assertThrows(
                NotSupportedOperationException.class,
                () -> calculator.calculate(5.0, operator)
        );

        assertThat(exception.getMessage(), containsString("not supported"));
    }

    /**
     * Tests sequential operations to ensure state is maintained correctly.
     */
    @Test
    void testSequentialOperations() {
        calculator.setCurrentValue(10.0);
        calculator.calculate(5.0, '+');  // 10 + 5 = 15
        calculator.calculate(3.0, '-');  // 15 - 3 = 12
        calculator.calculate(2.0, '*');  // 12 * 2 = 24
        calculator.calculate(4.0, '/');  // 24 / 4 = 6

        assertThat(calculator.getCurrentValue(), is(closeTo(6.0, 0.0001)));
    }

    /**
     * Tests default constructor of DivisionByZeroException.
     */
    @Test
    void testDivisionByZeroExceptionDefaultConstructor() {
        DivisionByZeroException exception = new DivisionByZeroException();
        assertThat(exception.getMessage(), containsString("not allowed"));
    }

    /**
     * Tests default constructor of NotSupportedOperationException.
     */
    @Test
    void testNotSupportedOperationExceptionDefaultConstructor() {
        NotSupportedOperationException exception = new NotSupportedOperationException();
        assertThat(exception.getMessage(), containsString("not supported"));
    }

    /**
     * Tests default constructor of NumberNotInAreaException.
     */
    @Test
    void testNumberNotInAreaExceptionDefaultConstructor() {
        NumberNotInAreaException exception = new NumberNotInAreaException();
        assertThat(exception.getMessage(), containsString("required area"));
    }
}