import java.util.Scanner;

public class CLICalculator {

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Advanced Java CLI Calculator ===");
        System.out.println("Format: number operator number");
        System.out.println("Example: 10 + 5");
        System.out.println("Type 'exit' to quit\n");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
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
                System.out.println("Result = " + result);

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid numbers");
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
