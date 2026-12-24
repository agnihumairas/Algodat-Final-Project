package algodat.stack;

import java.util.ArrayList;
import java.util.List;

/**
 * Converts infix arithmetic expressions to postfix (Reverse Polish Notation)
 * and evaluates postfix expressions using {@link LinkedStack}.
 * Evolved from the original StackQueue/MainStack.java with support for both
 * spaced and unspaced tokens, right-associative exponentiation ({@code ^}),
 * and strict validation for mismatched parentheses and division by zero.
 */
public final class InfixToPostfix {
    private InfixToPostfix() {
    }

    public static boolean isOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token)
                || "/".equals(token) || "^".equals(token);
    }

    public static int precedence(String operator) {
        return switch (operator) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            case "^" -> 3;
            default -> 0;
        };
    }

    private static boolean isRightAssociative(String operator) {
        return "^".equals(operator);
    }

    /**
     * Tokenizes either space-delimited ("( 3 + 4 ) * 2") or compact ("(3+4)*2") expressions.
     */
    public static List<String> tokenize(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Expression must not be null or blank");
        }
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (Character.isWhitespace(c)) {
                if (!current.isEmpty()) {
                    tokens.add(current.toString());
                    current.setLength(0);
                }
            } else if (c == '(' || c == ')' || c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                if (!current.isEmpty()) {
                    tokens.add(current.toString());
                    current.setLength(0);
                }
                tokens.add(String.valueOf(c));
            } else {
                current.append(c);
            }
        }
        if (!current.isEmpty()) {
            tokens.add(current.toString());
        }
        return tokens;
    }

    /**
     * Converts an infix expression into a space-delimited postfix expression.
     */
    public static String toPostfix(String infix) {
        List<String> tokens = tokenize(infix);
        Stack stack = new LinkedStack();
        StringBuilder output = new StringBuilder();

        for (String token : tokens) {
            if ("(".equals(token)) {
                stack.push(token);
            } else if (")".equals(token)) {
                while (!stack.isEmpty() && !"(".equals(stack.peek())) {
                    output.append(stack.pop()).append(' ');
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched closing parenthesis ')' in: " + infix);
                }
                stack.pop();
            } else if (isOperator(token)) {
                while (!stack.isEmpty() && isOperator(String.valueOf(stack.peek()))) {
                    String top = String.valueOf(stack.peek());
                    int topPrec = precedence(top);
                    int currPrec = precedence(token);
                    if (topPrec > currPrec || (topPrec == currPrec && !isRightAssociative(token))) {
                        output.append(stack.pop()).append(' ');
                    } else {
                        break;
                    }
                }
                stack.push(token);
            } else {
                output.append(token).append(' ');
            }
        }

        while (!stack.isEmpty()) {
            String top = String.valueOf(stack.pop());
            if ("(".equals(top)) {
                throw new IllegalArgumentException("Mismatched opening parenthesis '(' in: " + infix);
            }
            output.append(top).append(' ');
        }

        return output.toString().trim();
    }

    /**
     * Evaluates a space-delimited numeric postfix expression as an integer.
     */
    public static int evaluatePostfix(String postfix) {
        List<String> tokens = tokenize(postfix);
        Stack stack = new LinkedStack();

        for (String token : tokens) {
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: " + postfix);
                }
                int b = Integer.parseInt(String.valueOf(stack.pop()));
                int a = Integer.parseInt(String.valueOf(stack.pop()));
                int result = switch (token) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> {
                        if (b == 0) {
                            throw new ArithmeticException("Division by zero in postfix expression: " + postfix);
                        }
                        yield a / b;
                    }
                    case "^" -> (int) Math.pow(a, b);
                    default -> throw new IllegalArgumentException("Unknown operator: " + token);
                };
                stack.push(String.valueOf(result));
            } else {
                stack.push(token);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: " + postfix);
        }
        return Integer.parseInt(String.valueOf(stack.pop()));
    }

    /**
     * Convenience method converting and evaluating an infix expression in one call.
     */
    public static int evaluateInfix(String infix) {
        return evaluatePostfix(toPostfix(infix));
    }
}
