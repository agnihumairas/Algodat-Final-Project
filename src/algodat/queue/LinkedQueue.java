package algodat.queue;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Singly-linked-list-backed {@link Queue} composing {@link SinglyLinkedList}.
 * Preserves and upgrades the original StackQueue/Queue.java with O(1) enqueue/dequeue.
 */
public class LinkedQueue implements Queue {
    private final SinglyLinkedList list;

    public LinkedQueue() {
        this.list = new SinglyLinkedList();
    }

    @Override
    public void enqueue(Object data) {
        list.append(data);
    }

    @Override
    public Object dequeue() {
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
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue (empty)");
            return;
        }
        System.out.println("Queue (front -> rear): " + list);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
