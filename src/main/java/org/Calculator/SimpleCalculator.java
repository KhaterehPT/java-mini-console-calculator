package org.Calculator;

class SimpleCalculator {
    public static double calculate(double a, double b, char operator)
            throws InvalidOperationException, ArithmeticException {
        switch (operator) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("Division by zero!");
                return a / b;
            case '%':
                if (b == 0) throw new ArithmeticException("Division by zero!");
                return a % b;
            default:
                throw new InvalidOperationException("Invalid operation selected.");
        }
    }
}
