package com.example.calculator;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Calculator {
    private static final Logger LOGGER = Logger.getLogger(Calculator.class.getName());

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        LOGGER.info("Simple Calculator");
        LOGGER.log(Level.INFO, "Addition: {0}", calculator.add(10, 5));
        LOGGER.log(Level.INFO, "Subtraction: {0}", calculator.subtract(10, 5));
        LOGGER.log(Level.INFO, "Multiplication: {0}", calculator.multiply(10, 5));
        LOGGER.log(Level.INFO, "Division: {0}", calculator.divide(10, 5));
    }
}
