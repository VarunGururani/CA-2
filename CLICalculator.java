import java.util.*;

public class CLICalculator {

    static List<String> history = new ArrayList<>();

    // ================= PRECEDENCE =================
    static int precedence(String op) {
        return switch (op) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            default -> 0;
        };
    }

    // ================= APPLY OPERATOR =================
    static double apply(double b, double a, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Division by zero");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Invalid operator");
        };
    }

    // ================= TOKENIZER =================
    static List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (Character.isWhitespace(c)) continue;

            if (Character.isDigit(c) || c == '.') {
                num.append(c);
            } else {
                if (num.length() > 0) {
                    tokens.add(num.toString());
                    num.setLength(0);
                }

                if (Character.isLetter(c)) {
                    StringBuilder func = new StringBuilder();
                    while (i < expr.length() && Character.isLetter(expr.charAt(i))) {
                        func.append(expr.charAt(i++));
                    }
                    i--;
                    tokens.add(func.toString());
                } else {
                    tokens.add(String.valueOf(c));
                }
            }
        }

        if (num.length() > 0) tokens.add(num.toString());
        return tokens;
    }

    // ================= EVALUATOR =================
    static double evaluate(String expression) {
        Stack<Double> values = new Stack<>();
        Stack<String> ops = new Stack<>();

        List<String> tokens = tokenize(expression);

        for (int i = 0; i < tokens.size(); i++) {
            String t = tokens.get(i);

            if (t.matches("\\d+(\\.\\d+)?")) {
                values.push(Double.parseDouble(t));
            }

            else if (t.equals("(")) {
                ops.push(t);
            }

            else if (t.equals(")")) {
                while (!ops.peek().equals("(")) {
                    values.push(apply(values.pop(), values.pop(), ops.pop()));
                }
                ops.pop();

                if (!ops.isEmpty() && isFunction(ops.peek())) {
                    values.push(applyFunction(ops.pop(), values.pop()));
                }
            }

            else if (isOperator(t)) {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(t)) {
                    values.push(apply(values.pop(), values.pop(), ops.pop()));
                }
                ops.push(t);
            }

            else if (isFunction(t)) {
                ops.push(t);
            }

            else if (t.equals(",")) {
                // skip comma (for pow)
            }
        }

        while (!ops.isEmpty()) {
            String op = ops.pop();
            if (isFunction(op)) {
                values.push(applyFunction(op, values.pop()));
            } else {
                values.push(apply(values.pop(), values.pop(), op));
            }
        }

        return values.pop();
    }

    // ================= FUNCTIONS =================
    static boolean isOperator(String s) {
        return "+-*/".contains(s);
    }

    static boolean isFunction(String s) {
        return List.of("sqrt", "sin", "cos", "tan", "log").contains(s);
    }

    static double applyFunction(String fn, double a) {
        return switch (fn) {
            case "sqrt" -> Math.sqrt(a);
            case "sin" -> Math.sin(Math.toRadians(a));
            case "cos" -> Math.cos(Math.toRadians(a));
            case "tan" -> Math.tan(Math.toRadians(a));
            case "log" -> Math.log10(a);
            default -> throw new IllegalArgumentException("Unknown function");
        };
    }

    // ================= HISTORY =================
    static void showHistory() {
        if (history.isEmpty()) {
            System.out.println("History empty.");
            return;
        }
        history.forEach(System.out::println);
    }

    static void clearHistory() {
        history.clear();
        System.out.println("History cleared.");
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Java CLI Calculator (BODMAS Enabled) ===");
        System.out.println("Examples:");
        System.out.println(" 2 + 3 * 4");
        System.out.println(" (10 + 5) / 3");
        System.out.println(" sqrt(16) + sin(30)");
        System.out.println(" history | clear | exit\n");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) break;
            if (input.equalsIgnoreCase("history")) { showHistory(); continue; }
            if (input.equalsIgnoreCase("clear")) { clearHistory(); continue; }

            try {
                double result = evaluate(input);
                String record = input + " = " + result;
                history.add(record);
                System.out.println("Result = " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
