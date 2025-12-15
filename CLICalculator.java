import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CLICalculator {

    // ===== History =====
    static List<String> history = new ArrayList<>();

    // ===== Basic Operations =====
    static double add(double a, double b) { return a + b; }
    static double subtract(double a, double b) { return a - b; }
    static double multiply(double a, double b) { return a * b; }

    static double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }

    // ===== Scientific Operations =====
    static double power(double a, double b) { return Math.pow(a, b); }
    static double sqrt(double a) { return Math.sqrt(a); }

    static double sin(double a) { return Math.sin(Math.toRadians(a)); }
    static double cos(double a) { return Math.cos(Math.toRadians(a)); }
    static double tan(double a) { return Math.tan(Math.toRadians(a)); }

    static double log(double a) {
        if (a <= 0) throw new ArithmeticException("Log input must be positive");
        return Math.log10(a);
    }

    // ===== History Methods =====
    static void showHistory() {
        if (history.isEmpty()) {
            System.out.println("History is empty.");
            return;
        }
        System.out.println("---- Calculation History ----");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    static void clearHistory() {
        history.clear();
        System.out.println("History cleared.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Java Scientific CLI Calculator ===");
        System.out.println("Commands:");
        System.out.println(" a + b");
        System.out.println(" pow a b");
        System.out.println(" sqrt a");
        System.out.println(" sin a | cos a | tan a  (degrees)");
        System.out.println(" log a");
        System.out.println(" history | clear | exit\n");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) break;
            if (input.equalsIgnoreCase("history")) { showHistory(); continue; }
            if (input.equalsIgnoreCase("clear")) { clearHistory(); continue; }

            try {
                String[] parts = input.split(" ");
                double result;
                String record;

                // ----- Binary operators (+ - * /) -----
                if (parts.length == 3 && "+-*/".contains(parts[1])) {
                    double a = Double.parseDouble(parts[0]);
                    double b = Double.parseDouble(parts[2]);

                    result = switch (parts[1]) {
                        case "+" -> add(a, b);
                        case "-" -> subtract(a, b);
                        case "*" -> multiply(a, b);
                        case "/" -> divide(a, b);
                        default -> throw new IllegalArgumentException("Invalid operator");
                    };

                    record = a + " " + parts[1] + " " + b + " = " + result;
                }

                // ----- Power -----
                else if (parts.length == 3 && parts[0].equalsIgnoreCase("pow")) {
                    double a = Double.parseDouble(parts[1]);
                    double b = Double.parseDouble(parts[2]);
                    result = power(a, b);
                    record = "pow " + a + " " + b + " = " + result;
                }

                // ----- Unary scientific functions -----
                else if (parts.length == 2) {
                    double a = Double.parseDouble(parts[1]);

                    result = switch (parts[0].toLowerCase()) {
                        case "sqrt" -> sqrt(a);
                        case "sin" -> sin(a);
                        case "cos" -> cos(a);
                        case "tan" -> tan(a);
                        case "log" -> log(a);
                        default -> throw new IllegalArgumentException("Unknown command");
                    };

                    record = parts[0] + " " + a + " = " + result;
                }

                else {
                    throw new IllegalArgumentException("Invalid input format");
                }

                history.add(record);
                System.out.println("Result = " + result);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Calculator closed.");
    }
}
