import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CLICalculator {

    // ===== History Storage =====
    static List<String> history = new ArrayList<>();

    // ===== Arithmetic Functions =====
    static double add(double a, double b) {
        return a + b;
    }

    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    // ===== Expression Evaluator =====
    static double evaluate(double a, String operator, double b) {
        return switch (operator) {
            case "+" -> add(a, b);
            case "-" -> subtract(a, b);
            case "*" -> multiply(a, b);
            case "/" -> divide(a, b);
            default -> throw new IllegalArgumentException("Invalid operator");
        };
    }

    // ===== Print History =====
    static void printHistory() {
        if (history.isEmpty()) {
            System.out.println("History is empty.");
            return;
        }

        System.out.println("---- Calculation History ----");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    // ===== Clear History =====
    static void clearHistory() {
        history.clear();
        System.out.println("History cleared.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Advanced Java CLI Calculator ===");
        System.out.println("Commands:");
        System.out.println("  a + b      → Calculate");
        System.out.println("  history    → Show history");
        System.out.println("  clear      → Clear history");
        System.out.println("  exit       → Quit\n");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
            }

            if (input.equalsIgnoreCase("history")) {
                printHistory();
                continue;
            }

            if (input.equalsIgnoreCase("clear")) {
                clearHistory();
                continue;
            }

            try {
                String[] parts = input.split(" ");

                if (parts.length != 3) {
                    throw new IllegalArgumentException("Invalid format. Use: a + b");
                }

                double num1 = Double.parseDouble(parts[0]);
                String operator = parts[1];
                double num2 = Double.parseDouble(parts[2]);

                double result = evaluate(num1, operator, num2);

                String record = num1 + " " + operator + " " + num2 + " = " + result;
                history.add(record);

                System.out.println("Result = " + result);

            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format");
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
