package algodat.demo;

import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

/**
 * Demonstrates {@link LinkedStack} and {@link InfixToPostfix} including original samples.
 */
public final class StackDemo {
    private StackDemo() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  STACK & INFIX-TO-POSTFIX DEMO");
        System.out.println("========================================");

        System.out.println("\n[1] LinkedStack core operations:");
        Stack stack = new LinkedStack();
        stack.push("Layer-1");
        stack.push("Layer-2");
        stack.push("Layer-3");
        stack.printStack();
        System.out.println("peek()=" + stack.peek() + ", size()=" + stack.size());
        System.out.println("pop() =" + stack.pop() + ", new top=" + stack.peek());
        stack.clear();
        System.out.println("After clear -> isEmpty()=" + stack.isEmpty() + ", pop()=" + stack.pop());

        System.out.println("\n[2] InfixToPostfix (preserving original MainStack expressions + extensions):");
        String[] expressions = {
                "( 3 + 4 ) * 2",
                "10 - 2 * 3",
                "(8+2)*5-4/2",
                "2 ^ 3 ^ 2"
        };
        int[] expected = {14, 4, 48, 512};

        for (int i = 0; i < expressions.length; i++) {
            String postfix = InfixToPostfix.toPostfix(expressions[i]);
            int value = InfixToPostfix.evaluatePostfix(postfix);
            System.out.println("  Infix   : " + expressions[i]);
            System.out.println("  Postfix : " + postfix);
            System.out.println("  Result  : " + value);
            if (value != expected[i]) {
                throw new AssertionError("Expected " + expected[i] + " for " + expressions[i] + ", got " + value);
            }
            System.out.println();
        }

        System.out.println("[3] Validation guards:");
        try {
            InfixToPostfix.toPostfix("( 3 + 4 * 2");
            throw new AssertionError("Expected IllegalArgumentException for mismatched parenthesis");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught mismatched paren: " + e.getMessage());
        }
        try {
            InfixToPostfix.evaluateInfix("10 / 0");
            throw new AssertionError("Expected ArithmeticException for division by zero");
        } catch (ArithmeticException e) {
            System.out.println("  Caught division by zero: " + e.getMessage());
        }
    }
}
