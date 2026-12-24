package algodat.linkedlist;

import java.util.Objects;

/**
 * Circular singly linked list extending {@link LinkedList}.
 * Maintains {@code tail.getNext() == head} across all constructors and mutating
 * operations, and uses {@code do-while} traversal throughout.
 */
public class CircularSinglyLinkedList extends LinkedList {

    public CircularSinglyLinkedList() {
        super();
    }

    public CircularSinglyLinkedList(Object value) {
        super();
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        tail.setNext(head);
        length = 1;
    }

    private void ensureCircularLink() {
        if (head != null && tail != null) {
            tail.setNext(head);
        }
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
        ensureCircularLink();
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
        ensureCircularLink();
        length++;
    }

    @Override
    public Node removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node removed = head;
        if (length == 1) {
            head = null;
            tail = null;
            length = 0;
            removed.setNext(null);
            return removed;
        }
        head = head.getNext();
        ensureCircularLink();
        removed.setNext(null);
        length--;
        return removed;
    }

    @Override
    public Node removeLast() {
        if (isEmpty()) {
            return null;
        }
        Node removed = tail;
        if (length == 1) {
            head = null;
            tail = null;
            length = 0;
            removed.setNext(null);
            return removed;
        }
        Node prev = head;
        do {
            if (prev.getNext() == tail) {
                break;
            }
            prev = prev.getNext();
        } while (prev != head);
        tail = prev;
        ensureCircularLink();
        removed.setNext(null);
        length--;
        return removed;
    }

    @Override
    public Node get(int index) {
        if (isEmpty() || index < 0 || index >= length) {
            return null;
        }
        Node curr = head;
        int i = 0;
        do {
            if (i == index) {
                return curr;
            }
            curr = curr.getNext();
            i++;
        } while (curr != head);
        return null;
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
        Node prev = get(index - 1);
        Node newNode = new Node(value);
        newNode.setNext(prev.getNext());
        prev.setNext(newNode);
        length++;
        ensureCircularLink();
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
        ensureCircularLink();
        return removed;
    }

    @Override
    public int indexOf(Object value) {
        if (isEmpty()) {
            return -1;
        }
        Node curr = head;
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
        Node curr = head;
        do {
            if (Objects.equals(curr.getData(), value)) {
                return curr.getData();
            }
            curr = curr.getNext();
        } while (curr != head);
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
        do {
            Node candidate = prev.getNext();
            if (candidate == head) {
                break;
            }
            if (Objects.equals(candidate.getData(), value)) {
                prev.setNext(candidate.getNext());
                if (candidate == tail) {
                    tail = prev;
                }
                ensureCircularLink();
                candidate.setNext(null);
                length--;
                return true;
            }
            prev = candidate;
        } while (prev != head);
        return false;
    }

    @Override
    public void reverse() {
        if (length <= 1) {
            return;
        }
        Node prev = tail;
        Node curr = head;
        Node oldHead = head;
        do {
            Node next = curr.getNext();
            curr.setNext(prev);
            prev = curr;
            curr = next;
        } while (curr != oldHead);
        tail = oldHead;
        head = prev;
        ensureCircularLink();
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    /**
     * Verifies {@code tail.next == head} and that node count matches {@code length}.
     */
    public boolean verifyInvariant() {
        if (length == 0) {
            return head == null && tail == null;
        }
        if (head == null || tail == null || tail.getNext() != head) {
            return false;
        }
        int count = 0;
        Node curr = head;
        do {
            curr = curr.getNext();
            count++;
            if (count > length) {
                return false;
            }
        } while (curr != head);
        return count == length;
    }

    @Override
    public void printList() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "(empty circular)";
        }
        StringBuilder sb = new StringBuilder();
        Node curr = head;
        do {
            sb.append(curr.getData()).append(" -> ");
            curr = curr.getNext();
        } while (curr != head);
        sb.append("(back to head: ").append(head.getData()).append(")");
        return sb.toString();
    }
}
