package com.bhavesh.junit.junit_learning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Calculator Operations Test Suite")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ==========================================
    // Addition Tests
    // ==========================================
    @Nested
    @DisplayName("Addition Tests")
    class AdditionTests {

        @Test
        @DisplayName("Should add two positive numbers correctly")
        void testAddPositiveNumbers() {
            double actual = calculator.add(10.0, 20.0);
            assertEquals(30.0, actual, "10.0 + 20.0 should be 30.0");
        }

        @Test
        @DisplayName("Should add two negative numbers correctly")
        void testAddNegativeNumbers() {
            double actual = calculator.add(-5.0, -15.0);
            assertEquals(-20.0, actual, "-5.0 + -15.0 should be -20.0");
        }

        @Test
        @DisplayName("Should add with zero correctly")
        void testAddWithZero() {
            double actual = calculator.add(15.5, 0.0);
            assertEquals(15.5, actual, "15.5 + 0.0 should be 15.5");
        }
    }

    // ==========================================
    // Subtraction Tests
    // ==========================================
    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractionTests {

        @Test
        @DisplayName("Should subtract two numbers correctly")
        void testSubtractPositiveNumbers() {
            double actual = calculator.subtract(50.0, 20.0);
            assertEquals(30.0, actual, "50.0 - 20.0 should be 30.0");
        }

        @Test
        @DisplayName("Should return negative when subtracting larger from smaller")
        void testSubtractResultingInNegative() {
            double actual = calculator.subtract(10.0, 25.0);
            assertEquals(-15.0, actual, "10.0 - 25.0 should be -15.0");
        }
    }

    // ==========================================
    // Multiplication Tests
    // ==========================================
    @Nested
    @DisplayName("Multiplication Tests")
    class MultiplicationTests {

        @Test
        @DisplayName("Should multiply two positive numbers correctly")
        void testMultiplyPositiveNumbers() {
            double actual = calculator.multiply(5.0, 6.0);
            assertEquals(30.0, actual, "5.0 * 6.0 should be 30.0");
        }

        @Test
        @DisplayName("Should multiply with zero and return zero")
        void testMultiplyWithZero() {
            double actual = calculator.multiply(100.0, 0.0);
            assertEquals(0.0, actual, "Multiplying by zero should return 0.0");
        }

        @Test
        @DisplayName("Should multiply negative and positive numbers correctly")
        void testMultiplyNegativeNumbers() {
            double actual = calculator.multiply(-4.0, 5.0);
            assertEquals(-20.0, actual, "-4.0 * 5.0 should be -20.0");
        }
    }

    // ==========================================
    // Division Tests
    // ==========================================
    @Nested
    @DisplayName("Division Tests")
    class DivisionTests {

        @Test
        @DisplayName("Should divide two positive numbers correctly")
        void testDivideValidNumbers() {
            double actual = calculator.divide(10.0, 2.0);
            assertEquals(5.0, actual, "10.0 / 2.0 should be 5.0");
        }

        @Test
        @DisplayName("Should handle fractional results correctly")
        void testDivideFractionalResult() {
            double actual = calculator.divide(7.0, 2.0);
            assertEquals(3.5, actual, "7.0 / 2.0 should be 3.5");
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when divisor is zero")
        void testDivideByZero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0)
            );

            assertEquals("Divisor cannot be zero", exception.getMessage());
        }
    }
}
