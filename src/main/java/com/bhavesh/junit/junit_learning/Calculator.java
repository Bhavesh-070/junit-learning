package com.bhavesh.junit.junit_learning;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service class performing basic arithmetic operations with input validation and logging.
 */
public class Calculator {

    private static final Logger logger = LoggerFactory.getLogger(Calculator.class);

    public double add(double firstNumber, double secondNumber) {
        logger.debug("Performing addition: {} + {}", firstNumber, secondNumber);
        return firstNumber + secondNumber;
    }

    public double subtract(double firstNumber, double secondNumber) {
        logger.debug("Performing subtraction: {} - {}", firstNumber, secondNumber);
        return firstNumber - secondNumber;
    }

    public double multiply(double firstNumber, double secondNumber) {
        logger.debug("Performing multiplication: {} * {}", firstNumber, secondNumber);
        return firstNumber * secondNumber;
    }

    public double divide(double dividend, double divisor) {
        logger.debug("Performing division: {} / {}", dividend, divisor);
        if (divisor == 0) {
            logger.error("Division failed: divisor is zero (dividend: {})", dividend);
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return dividend / divisor;
    }
}
