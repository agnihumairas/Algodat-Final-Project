package algodat.linkedlist;

import java.util.Objects;

/**
 * Singly linked list extending {@link LinkedList}.
 * Preserves the original find/removeByValue/printList behavior while providing
 * O(1) append/prepend/removeFirst and full index-based CRUD operations.
 */
public class SinglyLinkedList extends LinkedList {

    public SinglyLinkedList() {
        super();
    }

    public SinglyLinkedList(Object value) {
        super();
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }

    @Override
    public void append(Object value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        length++;
    }

    @Override
    public void prepend(Object value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        length++;
    }

    @Override
    public Node removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node removed = head;
        head = head.getNext();
        removed.setNext(null);
        length--;
        if (length == 0) {
            tail = null;
        }
        return removed;
    }

    @Override
    public Node removeLast() {
        if (isEmpty()) {
            return null;
        }
        if (length == 1) {
            Node removed = head;
            head = null;
            tail = null;
            length = 0;
            return removed;
        }
        Node prev = head;
        while (prev.getNext() != tail) {
            prev = prev.getNext();
        }
        Node removed = tail;
        tail = prev;
        tail.setNext(null);
        length--;
        return removed;
    }

    @Override
    public Node get(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.getNext();
        }
        return curr;
    }

    @Override
    public boolean set(int index, Object value) {
        Node target = get(index);
        if (target == null) {
            return false;
        }
        target.setData(value);
        return true;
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
        Node newNode = new Node(value);
        Node prev = get(index - 1);
        newNode.setNext(prev.getNext());
        prev.setNext(newNode);
        length++;
        return true;
    }

    @Override
    public Node remove(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        Node prev = get(index - 1);
        Node removed = prev.getNext();
        prev.setNext(removed.getNext());
        removed.setNext(null);
        length--;
        return removed;
    }

    @Override
    public int indexOf(Object value) {
        Node curr = head;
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

    @Override
    public Object find(Object value) {
        Node curr = head;
        while (curr != null) {
            if (Objects.equals(curr.getData(), value)) {
                return curr.getData();
            }
            curr = curr.getNext();
        }
        return null;
    }

    @Override
    public boolean removeByValue(Object value) {
        if (isEmpty()) {
            return false;
        }
        if (Objects.equals(head.getData(), value)) {
            removeFirst();
            return true;
        }
        Node prev = head;
        while (prev.getNext() != null && !Objects.equals(prev.getNext().getData(), value)) {
            prev = prev.getNext();
        }
        if (prev.getNext() == null) {
            return false;
        }
        Node removed = prev.getNext();
        prev.setNext(removed.getNext());
        if (removed == tail) {
            tail = prev;
        }
        removed.setNext(null);
        length--;
        return true;
    }

    @Override
    public void reverse() {
        if (length <= 1) {
            return;
        }
        Node prev = null;
        Node curr = head;
        tail = head;
        while (curr != null) {
            Node next = curr.getNext();
            curr.setNext(prev);
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    @Override
    public void printList() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "null (empty)";
        }
        StringBuilder sb = new StringBuilder();
        Node curr = head;
        while (curr != null) {
            sb.append(curr.getData()).append(" -> ");
            curr = curr.getNext();
        }
        sb.append("null");
        return sb.toString();
    }
}
