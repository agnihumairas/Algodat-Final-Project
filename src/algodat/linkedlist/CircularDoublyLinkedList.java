package algodat.linkedlist;

import java.util.Objects;

/**
 * Circular doubly linked list backed by {@link DoubleNode}.
 * Maintains both {@code tail.getNext() == head} and {@code head.getPrev() == tail}
 * across every constructor and mutating operation, with O(n/2) bidirectional access.
 */
public class CircularDoublyLinkedList extends DoublyLinkedList {

    public CircularDoublyLinkedList() {
        super();
    }

    public CircularDoublyLinkedList(Object value) {
        super();
        DoubleNode newNode = new DoubleNode(value);
        head = newNode;
        tail = newNode;
        ensureCircularLinks();
        length = 1;
    }

    private void ensureCircularLinks() {
        if (head != null && tail != null) {
            tail.setNext(head);
            head.setPrev(tail);
        }
    }

    @Override
    public void append(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
        ensureCircularLinks();
        length++;
    }

    @Override
    public void prepend(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        ensureCircularLinks();
        length++;
    }

    @Override
    public DoubleNode removeFirst() {
        if (isEmpty()) {
            return null;
        }
        DoubleNode removed = head;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            ensureCircularLinks();
        }
        removed.setPrev(null);
        removed.setNext(null);
        length--;
        return removed;
    }

    @Override
    public DoubleNode removeLast() {
        if (isEmpty()) {
            return null;
        }
        DoubleNode removed = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.getPrev();
            ensureCircularLinks();
        }
        removed.setPrev(null);
        removed.setNext(null);
        length--;
        return removed;
    }

    @Override
    public boolean insert(int index, Object value) {
        if (index < 0 || index > length) {
            return false;
        }
        if (index == 0) {
            prepend(value);
            return true;
        }
        if (index == length) {
            append(value);
            return true;
        }
        DoubleNode newNode = new DoubleNode(value);
        DoubleNode after = get(index);
        DoubleNode before = after.getPrev();
        before.setNext(newNode);
        newNode.setPrev(before);
        newNode.setNext(after);
        after.setPrev(newNode);
        length++;
        ensureCircularLinks();
        return true;
    }

    @Override
    public DoubleNode remove(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        DoubleNode removed = get(index);
        DoubleNode before = removed.getPrev();
        DoubleNode after = removed.getNext();
        before.setNext(after);
        after.setPrev(before);
        removed.setPrev(null);
        removed.setNext(null);
        length--;
        ensureCircularLinks();
        return removed;
    }

    @Override
    public int indexOf(Object value) {
        if (isEmpty()) {
            return -1;
        }
        DoubleNode curr = head;
        int idx = 0;
        do {
            if (Objects.equals(curr.getData(), value)) {
                return idx;
            }
            curr = curr.getNext();
            idx++;
        } while (curr != head);
        return -1;
    }

    @Override
    public Object find(Object value) {
        if (isEmpty()) {
            return null;
        }
        DoubleNode curr = head;
        do {
            if (Objects.equals(curr.getData(), value)) {
                return curr.getData();
            }
            curr = curr.getNext();
        } while (curr != head);
        return null;
    }

    @Override
    public void reverse() {
        if (length <= 1) {
            return;
        }
        DoubleNode curr = head;
        DoubleNode oldHead = head;
        do {
            DoubleNode next = curr.getNext();
            curr.setNext(curr.getPrev());
            curr.setPrev(next);
            curr = next;
        } while (curr != oldHead);
        head = tail;
        tail = oldHead;
        ensureCircularLinks();
    }

    /**
     * Verifies both {@code tail.next == head} and {@code head.prev == tail}
     * and checks forward/backward cycle counts against {@code length}.
     */
    public boolean verifyInvariant() {
        if (length == 0) {
            return head == null && tail == null;
        }
        if (head == null || tail == null || tail.getNext() != head || head.getPrev() != tail) {
            return false;
        }
        int forwardCount = 0;
        DoubleNode curr = head;
        do {
            if (curr.getNext().getPrev() != curr || curr.getPrev().getNext() != curr) {
                return false;
            }
            curr = curr.getNext();
            forwardCount++;
            if (forwardCount > length) {
                return false;
            }
        } while (curr != head);
        return forwardCount == length;
    }

    @Override
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("(empty circular)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        DoubleNode curr = tail;
        do {
            sb.append(curr.getData()).append(" <-> ");
            curr = curr.getPrev();
        } while (curr != tail);
        sb.append("(back to tail: ").append(tail.getData()).append(")");
        System.out.println(sb);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "(empty circular)";
        }
        StringBuilder sb = new StringBuilder();
        DoubleNode curr = head;
        do {
            sb.append(curr.getData()).append(" <-> ");
            curr = curr.getNext();
        } while (curr != head);
        sb.append("(back to head: ").append(head.getData()).append(")");
        return sb.toString();
    }
}
