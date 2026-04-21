package org.etf.bl;

/**
 * Demo class to demonstrate Calculator and CalculatorAdvanced functionality.
 * This class is for testing purposes only and is not part of the main assignment.
 *
 * @author Danijela Obradovic
 * @version 1.0
 */
public class Main {

    /**
     * Main method to run calculator demonstrations.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== CALCULATOR DEMO ===\n");

        // Test basic Calculator
        testBasicCalculator();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Test CalculatorAdvanced
        testAdvancedCalculator();
    }

    /**
     * Demonstrates basic Calculator operations.
     */
    private static void testBasicCalculator() {
        System.out.println("--- Basic Calculator ---");

        Calculator calc = new Calculator();
        System.out.println("Initial value: " + calc.getCurrentValue());

        // Addition
        calc.calculate(10.0, '+');
        System.out.println("After adding 10: " + calc.getCurrentValue());

        // Subtraction
        calc.calculate(3.0, '-');
        System.out.println("After subtracting 3: " + calc.getCurrentValue());

        // Multiplication
        calc.calculate(2.0, '*');
        System.out.println("After multiplying by 2: " + calc.getCurrentValue());

        // Division
        calc.calculate(7.0, '/');
        System.out.println("After dividing by 7: " + calc.getCurrentValue());

        // Test division by zero
        System.out.println("\nTesting division by zero:");
        try {
            calc.calculate(0.0, '/');
        } catch (DivisionByZeroException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Test unsupported operation
        System.out.println("\nTesting unsupported operation:");
        try {
            calc.calculate(5.0, '%');
        } catch (NotSupportedOperationException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    /**
     * Demonstrates CalculatorAdvanced operations.
     */
    private static void testAdvancedCalculator() {
        System.out.println("--- Advanced Calculator ---");

        CalculatorAdvanced calc = new CalculatorAdvanced();

        // Test power operations
        System.out.println("\n** Power Operations **");
        calc.setCurrentValue(2.0);
        System.out.println("Base value: " + calc.getCurrentValue());

        calc.calculateAdvanced('3');
        System.out.println("2^3 = " + calc.getCurrentValue());

        calc.setCurrentValue(5.0);
        calc.calculateAdvanced('2');
        System.out.println("5^2 = " + calc.getCurrentValue());

        // Test factorial
        System.out.println("\n** Factorial Operations **");
        calc.setCurrentValue(5.0);
        System.out.println("Base value: " + calc.getCurrentValue());
        calc.calculateAdvanced('!');
        System.out.println("5! = " + calc.getCurrentValue());

        calc.setCurrentValue(7.0);
        calc.calculateAdvanced('!');
        System.out.println("7! = " + calc.getCurrentValue());

        // Test factorial out of range
        System.out.println("\nTesting factorial out of range:");
        try {
            calc.setCurrentValue(15.0);
            calc.calculateAdvanced('!');
        } catch (NumberNotInAreaException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Test Armstrong numbers
        System.out.println("\n** Armstrong Numbers **");
        testArmstrongNumber(153);
        testArmstrongNumber(370);
        testArmstrongNumber(1634);
        testArmstrongNumber(100);  // Not Armstrong

        // Test Perfect numbers
        System.out.println("\n** Perfect Numbers **");
        testPerfectNumber(6);
        testPerfectNumber(28);
        testPerfectNumber(496);
        testPerfectNumber(10);  // Not Perfect

        // Test characteristic with number < 1
        System.out.println("\nTesting characteristic with number < 1:");
        try {
            calc.setCurrentValue(0.0);
            calc.hasCharacteristic('A');
        } catch (NumberNotInAreaException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Test unsupported characteristic
        System.out.println("\nTesting unsupported characteristic:");
        try {
            calc.setCurrentValue(10.0);
            calc.hasCharacteristic('X');
        } catch (NotSupportedOperationException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Test combined operations
        System.out.println("\n** Combined Operations **");
        calc.setCurrentValue(2.0);
        System.out.println("Starting with: " + calc.getCurrentValue());

        calc.calculate(3.0, '+');
        System.out.println("After adding 3: " + calc.getCurrentValue());

        calc.calculateAdvanced('2');
        System.out.println("After squaring: " + calc.getCurrentValue());

        calc.calculate(5.0, '-');
        System.out.println("After subtracting 5: " + calc.getCurrentValue());

        System.out.println("\nFinal result: " + calc.getCurrentValue());
    }

    /**
     * Tests if a number is an Armstrong number.
     *
     * @param number the number to test
     */
    private static void testArmstrongNumber(int number) {
        CalculatorAdvanced calc = new CalculatorAdvanced();
        calc.setCurrentValue((double) number);
        boolean isArmstrong = calc.hasCharacteristic('A');
        System.out.println(number + " is Armstrong: " + isArmstrong);
    }

    /**
     * Tests if a number is a Perfect number.
     *
     * @param number the number to test
     */
    private static void testPerfectNumber(int number) {
        CalculatorAdvanced calc = new CalculatorAdvanced();
        calc.setCurrentValue((double) number);
        boolean isPerfect = calc.hasCharacteristic('P');
        System.out.println(number + " is Perfect: " + isPerfect);
    }
}