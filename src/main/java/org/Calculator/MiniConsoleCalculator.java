package org.Calculator;

import java.util.ArrayList;
import java.util.Scanner;

public class MiniConsoleCalculator {
    private static Scanner scanner = new Scanner(System.in);
    private static OperationHistory history = new OperationHistory();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("Your choice: ");

            switch (choice) {
                case 1 -> handleSimpleOperations();
                case 2 -> handleAdvancedOperations();
                case 3 -> history.show();
                case 4 -> history.clear();
                case 0 -> running = false;
                default -> {
                    try {
                        throw new InvalidOperationException("Invalid menu selection.");
                    } catch (InvalidOperationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
        }

        System.out.println("Exiting program...");
    }

    private static void printMenu() {
        System.out.println("\n=== Mini Console Calculator ===");
        System.out.println("1. Simple Operations (Two Numbers)");
        System.out.println("2. Advanced Operations (List of Numbers)");
        System.out.println("3. Show History");
        System.out.println("4. Clear History");
        System.out.println("0. Exit");
    }

    private static void handleSimpleOperations() {
        try {
            double a = getDoubleInput("Enter first number: ");
            double b = getDoubleInput("Enter second number: ");
            System.out.print("Enter operation (+, -, *, /, %): ");
            char op = scanner.next().charAt(0);

            double result = SimpleCalculator.calculate(a, b, op);
            String operation = a + " " + op + " " + b + " = " + result;
            System.out.println("Result: " + result);
            history.add(operation);
        } catch (InvalidOperationException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleAdvancedOperations() {
        try {
            int n = getIntInput("Enter number of values: ");
            if (n <= 0) throw new InvalidOperationException("Number of values must be > 0.");

            ArrayList<Double> numbers = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                numbers.add(getDoubleInput("Enter number " + (i + 1) + ": "));
            }

            System.out.println("Advanced Operations:");
            System.out.println("1. Sum");
            System.out.println("2. Average");
            System.out.println("3. Max");
            System.out.println("4. Min");
            int choice = getIntInput("Your choice: ");
            double result;
            String operation = "";

            switch (choice) {
                case 1 -> { result = AdvancedCalculator.sum(numbers); operation = "Sum " + numbers + " = " + result; }
                case 2 -> { result = AdvancedCalculator.average(numbers); operation = "Average " + numbers + " = " + result; }
                case 3 -> { result = AdvancedCalculator.max(numbers); operation = "Max " + numbers + " = " + result; }
                case 4 -> { result = AdvancedCalculator.min(numbers); operation = "Min " + numbers + " = " + result; }
                default -> throw new InvalidOperationException("Invalid advanced operation.");
            }

            System.out.println("Result: " + result);
            history.add(operation);

        } catch (InvalidOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.next());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.next());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
    }
}
