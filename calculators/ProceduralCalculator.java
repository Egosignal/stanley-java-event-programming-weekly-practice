package calculators;

import java.util.Scanner;

/** Console calculator using a switch and helper method. */
public class ProceduralCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double left = readNumber(input, "First number: ");
            System.out.print("Operator (+, -, *, /): ");
            String operator = input.nextLine().trim();
            double right = readNumber(input, "Second number: ");
            try { System.out.printf("Result: %.4f%n", calculate(left, right, operator)); }
            catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
        }
    }

    static double calculate(double left, double right, String operator) {
        switch (operator) {
            case "+": return left + right;
            case "-": return left - right;
            case "*": return left * right;
            case "/": if (right != 0) return left / right; throw new IllegalArgumentException("Cannot divide by zero.");
            default: throw new IllegalArgumentException("Choose +, -, *, or /.");
        }
    }

    private static double readNumber(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(input.nextLine().trim()); }
            catch (NumberFormatException error) { System.out.println("Enter a number."); }
        }
    }
}
