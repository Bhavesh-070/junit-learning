package com.bhavesh.junit.junit_learning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

	private Calculator calculator;

	@BeforeEach
	void setUp() {
		calculator = new Calculator();
	}

	@Test
	@DisplayName("Should add two positive numbers correctly")
	void testAddPositiveNumbers() {
		// 1. (Inputs)
		double num1 = 10.0;
		double num2 = 20.0;
		double expected = 30.0;
		// 2. Act (Call the actual method)
		double actual = calculator.add(num1, num2);
		// 3. Assert (Verify actual vs expected)
		assertEquals(expected, actual, "10.0 + 20.0 should be 30.0");
	}

	@Test
	@DisplayName("Should add negative numbers correctly")
	void testAddNegativeNumbers() {
		double actual = calculator.add(-5.0, -15.0);
		assertEquals(-20.0, actual);
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when divisor is zero")
	void testDivideByZero() {
		// assertThrows takes:
		// 1. Expected Exception Class
		// 2. A lambda expression () -> methodCall
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> calculator.divide(10.0, 0.0));

		// Verify the exception message
		assertEquals("Divisor cannot be zero", exception.getMessage());
	}

}
