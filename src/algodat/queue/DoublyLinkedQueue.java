package algodat.queue;

import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;

/**
 * Doubly-linked-list-backed {@link Queue} composing {@link DoublyLinkedList}.
 * Supports O(1) FIFO queue operations plus double-ended (deque) operations
 * such as {@link #enqueueFront}, {@link #dequeueRear}, and {@link #peekRear}.
 */
public class DoublyLinkedQueue implements Queue {
    private final DoublyLinkedList list;

    public DoublyLinkedQueue() {
        this.list = new DoublyLinkedList();
    }

    @Override
    public void enqueue(Object data) {
        list.append(data);
    }

    public void enqueueFront(Object data) {
        list.prepend(data);
    }

    @Override
    public Object dequeue() {
        DoubleNode removed = list.removeFirst();
        return removed != null ? removed.getData() : null;
    }

    public Object dequeueRear() {
        DoubleNode removed = list.removeLast();
        return removed != null ? removed.getData() : null;
    }

    @Override
    public Object peek() {
        DoubleNode head = list.getHead();
        return head != null ? head.getData() : null;
    }

    public Object peekRear() {
        DoubleNode tail = list.getTail();
        return tail != null ? tail.getData() : null;
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.getLength();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("DoublyLinkedQueue (empty)");
            return;
        }
        System.out.println("DoublyLinkedQueue (front <-> rear): " + list);
    }

    public void printReverse() {
        list.printReverse();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
