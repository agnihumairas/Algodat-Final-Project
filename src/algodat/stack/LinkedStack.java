package algodat.stack;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Linked-list-backed {@link Stack} composing {@link SinglyLinkedList}.
 * All core operations (push, pop, peek, isEmpty, size) run in O(1) time.
 */
public class LinkedStack implements Stack {
    private final SinglyLinkedList list;

    public LinkedStack() {
        this.list = new SinglyLinkedList();
    }

    @Override
    public void push(Object data) {
        list.prepend(data);
    }

    @Override
    public Object pop() {
        Node removed = list.removeFirst();
        return removed != null ? removed.getData() : null;
    }

    @Override
    public Object peek() {
        Node head = list.getHead();
        return head != null ? head.getData() : null;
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
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack (empty)");
            return;
        }
        System.out.println("Stack (top -> bottom): " + list);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
