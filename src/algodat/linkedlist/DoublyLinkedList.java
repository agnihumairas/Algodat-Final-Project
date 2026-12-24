package algodat.linkedlist;

import java.util.Objects;

/**
 * Doubly linked list backed by {@link DoubleNode}.
 * Provides O(1) head/tail operations and O(n/2) bidirectional index access.
 */
public class DoublyLinkedList {
    protected DoubleNode head;
    protected DoubleNode tail;
    protected int length;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public DoublyLinkedList(Object value) {
        DoubleNode newNode = new DoubleNode(value);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }

    public DoubleNode getHead() {
        return head;
    }

    public DoubleNode getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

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
        length++;
    }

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
        length++;
    }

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
            head.setPrev(null);
            removed.setNext(null);
        }
        length--;
        return removed;
    }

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
            tail.setNext(null);
            removed.setPrev(null);
        }
        length--;
        return removed;
    }

    /**
     * Bidirectional O(n/2) lookup starting from head or tail depending on index.
     */
    public DoubleNode get(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        DoubleNode curr;
        if (index < length / 2) {
            curr = head;
            for (int i = 0; i < index; i++) {
                curr = curr.getNext();
            }
        } else {
            curr = tail;
            for (int i = length - 1; i > index; i--) {
                curr = curr.getPrev();
            }
        }
        return curr;
    }

    public boolean set(int index, Object value) {
        DoubleNode target = get(index);
        if (target == null) {
            return false;
        }
        target.setData(value);
        return true;
    }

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
        return true;
    }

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
        return removed;
    }

    public int indexOf(Object value) {
        DoubleNode curr = head;
        int idx = 0;
        while (curr != null) {
            if (Objects.equals(curr.getData(), value)) {
                return idx;
            }
            curr = curr.getNext();
            idx++;
        }
        return -1;
    }

    public Object find(Object value) {
        DoubleNode curr = head;
        while (curr != null) {
            if (Objects.equals(curr.getData(), value)) {
                return curr.getData();
            }
            curr = curr.getNext();
        }
        return null;
    }

    public boolean removeByValue(Object value) {
        int idx = indexOf(value);
        if (idx < 0) {
            return false;
        }
        remove(idx);
        return true;
    }

    public void reverse() {
        if (length <= 1) {
            return;
        }
        DoubleNode curr = head;
        DoubleNode temp = null;
        while (curr != null) {
            temp = curr.getPrev();
            curr.setPrev(curr.getNext());
            curr.setNext(temp);
            curr = curr.getPrev();
        }
        temp = head;
        head = tail;
        tail = temp;
    }

    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    public void printList() {
        System.out.println(this);
    }

    public void printReverse() {
        if (isEmpty()) {
            System.out.println("null (empty)");
            return;
        }
        StringBuilder sb = new StringBuilder("null <- ");
        DoubleNode curr = tail;
        while (curr != null) {
            sb.append(curr.getData());
            if (curr.getPrev() != null) {
                sb.append(" <-> ");
            }
            curr = curr.getPrev();
        }
        sb.append(" -> null");
        System.out.println(sb);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "null (empty)";
        }
        StringBuilder sb = new StringBuilder("null <- ");
        DoubleNode curr = head;
        while (curr != null) {
            sb.append(curr.getData());
            if (curr.getNext() != null) {
                sb.append(" <-> ");
            }
            curr = curr.getNext();
        }
        sb.append(" -> null");
        return sb.toString();
    }
}
