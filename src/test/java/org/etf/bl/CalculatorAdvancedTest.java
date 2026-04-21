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
 * Test class for CalculatorAdvanced.
 * Contains unit tests for advanced calculator operations including
 * power, factorial, and number characteristics (Armstrong and Perfect numbers).
 *
 * @author Danijela Obradovic
 * @version 1.0
 */

class CalculatorAdvancedTest {

    private CalculatorAdvanced calculator;

    /**
     * Sets up a fresh CalculatorAdvanced instance before each test.
     */

    @BeforeEach
    void setUp() {
        calculator = new CalculatorAdvanced();
    }

    /**
     * Tests that the constructor initializes currentValue to 0.0.
     */

    @Test
    void testConstructorInitializesCurrentValueToZero() {
        assertThat(calculator.getCurrentValue(), is(equalTo(0.0)));
    }

    /**
     * Tests power operation (raising to power 0-9).
     *
     * @param base the base value (currentValue)
     * @param action the power to raise to (as char '0'-'9')
     * @param expected the expected result
     */

    @ParameterizedTest
    @CsvSource({
            "2.0, '0', 1.0",      // 2^0 = 1
            "2.0, '1', 2.0",      // 2^1 = 2
            "2.0, '2', 4.0",      // 2^2 = 4
            "2.0, '3', 8.0",      // 2^3 = 8
            "3.0, '2', 9.0",      // 3^2 = 9
            "5.0, '2', 25.0",     // 5^2 = 25
            "10.0, '2', 100.0",   // 10^2 = 100
            "4.0, '3', 64.0",     // 4^3 = 64
            "1.0, '9', 1.0",      // 1^9 = 1
            "0.0, '5', 0.0"       // 0^5 = 0
    })
    void testPowerOperation(Double base, char action, Double expected) {
        calculator.setCurrentValue(base);
        calculator.calculateAdvanced(action);
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests factorial operation for valid range [0, 10].
     *
     * @param value the value to calculate factorial for
     * @param expected the expected factorial result
     */

    @ParameterizedTest
    @CsvSource({
            "0.0, 1.0",          // 0! = 1
            "1.0, 1.0",          // 1! = 1
            "2.0, 2.0",          // 2! = 2
            "3.0, 6.0",          // 3! = 6
            "4.0, 24.0",         // 4! = 24
            "5.0, 120.0",        // 5! = 120
            "6.0, 720.0",        // 6! = 720
            "7.0, 5040.0",       // 7! = 5040
            "8.0, 40320.0",      // 8! = 40320
            "9.0, 362880.0",     // 9! = 362880
            "10.0, 3628800.0"    // 10! = 3628800
    })
    void testFactorialOperation(Double value, Double expected) {
        calculator.setCurrentValue(value);
        calculator.calculateAdvanced('!');
        assertThat(calculator.getCurrentValue(), is(closeTo(expected, 0.0001)));
    }

    /**
     * Tests that factorial throws NumberNotInAreaException for negative numbers.
     */

    @Test
    void testFactorialWithNegativeNumberThrowsException() {
        calculator.setCurrentValue(-5.0);

        NumberNotInAreaException exception = assertThrows(
                NumberNotInAreaException.class,
                () -> calculator.calculateAdvanced('!')
        );

        assertThat(exception.getMessage(), containsString("[0, 10]"));
    }

    /**
     * Tests that factorial throws NumberNotInAreaException for numbers > 10.
     */

    @Test
    void testFactorialWithNumberGreaterThan10ThrowsException() {
        calculator.setCurrentValue(11.0);

        NumberNotInAreaException exception = assertThrows(
                NumberNotInAreaException.class,
                () -> calculator.calculateAdvanced('!')
        );

        assertThat(exception.getMessage(), containsString("[0, 10]"));
    }

    /**
     * Tests that unsupported actions throw NotSupportedOperationException.
     *
     * @param action the unsupported action character
     */

    @ParameterizedTest
    @ValueSource(chars = {'a', 'Z', '+', '-', '*', '/', '#', '@', '%'})
    void testUnsupportedActionThrowsException(char action) {
        calculator.setCurrentValue(5.0);

        NotSupportedOperationException exception = assertThrows(
                NotSupportedOperationException.class,
                () -> calculator.calculateAdvanced(action)
        );

        assertThat(exception.getMessage(), containsString("not supported"));
    }

    /**
     * Tests Armstrong number detection.
     * Armstrong numbers: 1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407, 1634...
     *
     * @param value the number to check
     */

    @ParameterizedTest
    @ValueSource(doubles = {1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 153.0, 370.0, 371.0, 407.0, 1634.0})
    void testArmstrongNumbers(Double value) {
        calculator.setCurrentValue(value);
        assertThat(calculator.hasCharacteristic('A'), is(true));
    }

    /**
     * Tests non-Armstrong number detection.
     *
     * @param value the number to check (not Armstrong)
     */

    @ParameterizedTest
    @ValueSource(doubles = {10.0, 11.0, 100.0, 152.0, 154.0, 200.0, 1000.0})
    void testNonArmstrongNumbers(Double value) {
        calculator.setCurrentValue(value);
        assertThat(calculator.hasCharacteristic('A'), is(false));
    }

    /**
     * Tests Perfect number detection.
     * Perfect numbers: 6, 28, 496, 8128...
     *
     * @param value the number to check
     */

    @ParameterizedTest
    @ValueSource(doubles = {6.0, 28.0, 496.0, 8128.0})
    void testPerfectNumbers(Double value) {
        calculator.setCurrentValue(value);
        assertThat(calculator.hasCharacteristic('P'), is(true));
    }

    /**
     * Tests non-Perfect number detection.
     *
     * @param value the number to check (not Perfect)
     */

    @ParameterizedTest
    @ValueSource(doubles = {1.0, 2.0, 5.0, 7.0, 10.0, 27.0, 100.0, 500.0})
    void testNonPerfectNumbers(Double value) {
        calculator.setCurrentValue(value);
        assertThat(calculator.hasCharacteristic('P'), is(false));
    }

    /**
     * Tests that hasCharacteristic throws NumberNotInAreaException for numbers less than 1.
     */

    @Test
    void testHasCharacteristicWithNumberLessThan1ThrowsException() {
        calculator.setCurrentValue(0.0);

        NumberNotInAreaException exception = assertThrows(
                NumberNotInAreaException.class,
                () -> calculator.hasCharacteristic('A')
        );

        assertThat(exception.getMessage(), containsString("greater than or equal to 1"));
    }

    /**
     * Tests that hasCharacteristic throws NotSupportedOperationException for unsupported characteristics.
     *
     * @param characteristic the unsupported characteristic
     */

    @ParameterizedTest
    @ValueSource(chars = {'B', 'C', 'X', 'Z', '1', '!', '@'})
    void testUnsupportedCharacteristicThrowsException(char characteristic) {
        calculator.setCurrentValue(10.0);

        NotSupportedOperationException exception = assertThrows(
                NotSupportedOperationException.class,
                () -> calculator.hasCharacteristic(characteristic)
        );

        assertThat(exception.getMessage(), containsString("not supported"));
    }

    /**
     * Tests that CalculatorAdvanced inherits Calculator's basic operations.
     */

    @Test
    void testInheritedCalculateMethod() {
        calculator.setCurrentValue(10.0);
        calculator.calculate(5.0, '+');
        assertThat(calculator.getCurrentValue(), is(closeTo(15.0, 0.0001)));
    }

    /**
     * Tests combining basic and advanced operations.
     */

    @Test
    void testCombinedOperations() {
        calculator.setCurrentValue(2.0);
        calculator.calculate(3.0, '+');      // 2 + 3 = 5
        calculator.calculateAdvanced('2');   // 5^2 = 25
        calculator.calculate(5.0, '-');      // 25 - 5 = 20
        calculator.calculate(2.0, '/');      // 20 / 2 = 10

        assertThat(calculator.getCurrentValue(), is(closeTo(10.0, 0.0001)));
    }

    /**
     * Tests power operation with negative base.
     */
    @Test
    void testPowerWithNegativeBase() {
        calculator.setCurrentValue(-2.0);
        calculator.calculateAdvanced('3');
        assertThat(calculator.getCurrentValue(), is(closeTo(-8.0, 0.0001)));
    }

    /**
     * Tests power operation with zero base.
     */
    @Test
    void testPowerWithZeroBase() {
        calculator.setCurrentValue(0.0);
        calculator.calculateAdvanced('5');
        assertThat(calculator.getCurrentValue(), is(closeTo(0.0, 0.0001)));
    }

    /**
     * Tests isPerfectNumber with 1 (edge case).
     */
    @Test
    void testPerfectNumberWithOne() {
        calculator.setCurrentValue(1.0);
        assertThat(calculator.hasCharacteristic('P'), is(false));
    }
}