package algodat.queue;

/**
 * Queue ADT interface (FIFO — First-In, First-Out).
 */
public interface Queue {
    void enqueue(Object data);

    Object dequeue();

    Object peek();

    boolean isEmpty();

    int size();

    void clear();

    void printQueue();
}
