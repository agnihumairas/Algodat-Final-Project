package algodat.stack;

/**
 * Stack ADT interface (LIFO — Last-In, First-Out).
 */
public interface Stack {
    void push(Object data);

    Object pop();

    Object peek();

    boolean isEmpty();

    int size();

    void clear();

    void printStack();
}
