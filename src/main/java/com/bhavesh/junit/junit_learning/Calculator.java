package com.bhavesh.junit.junit_learning;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service class performing basic arithmetic operations with input validation and logging.
 */
public class Calculator {

    private static final Logger logger = LoggerFactory.getLogger(Calculator.class);

    /**
     * Adds two numbers.
     *
     * @param firstNumber  the first operand
     * @param secondNumber the second operand
     * @return the sum of the two operands
     */
    public double add(double firstNumber, double secondNumber) {
        logger.debug("Performing addition: {} + {}", firstNumber, secondNumber);
        return firstNumber + secondNumber;
    }

    /**
     * Subtracts one number from another.
     *
     * @param firstNumber  the number to subtract from
     * @param secondNumber the number to subtract
     * @return the difference, negative when the second operand is the larger
     */
    public double subtract(double firstNumber, double secondNumber) {
        logger.debug("Performing subtraction: {} - {}", firstNumber, secondNumber);
        return firstNumber - secondNumber;
    }

    /**
     * Multiplies two numbers.
     *
     * @param firstNumber  the first operand
     * @param secondNumber the second operand
     * @return the product of the two operands
     */
    public double multiply(double firstNumber, double secondNumber) {
        logger.debug("Performing multiplication: {} * {}", firstNumber, secondNumber);
        return firstNumber * secondNumber;
    }

    /**
     * Divides one number by another.
     *
     * @param dividend the number to divide
     * @param divisor  the number to divide by; must not be zero
     * @return the quotient of the two operands
     * @throws IllegalArgumentException if {@code divisor} is zero
     */
    public double divide(double dividend, double divisor) {
        logger.debug("Performing division: {} / {}", dividend, divisor);
        if (divisor == 0) {
            logger.error("Division failed: divisor is zero (dividend: {})", dividend);
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return dividend / divisor;
    }
}
