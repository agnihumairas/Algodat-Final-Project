package algodat.linkedlist;

/**
 * Abstract base ADT for node-based linked lists using {@link Node}.
 * Evolves the original unpackaged AbstractDaftar with tail tracking, length,
 * index-based CRUD operations, and cross-package head/tail accessors for sorting.
 */
public abstract class LinkedList {
    protected Node head;
    protected Node tail;
    protected int length;

    protected LinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public abstract void append(Object value);

    public abstract void prepend(Object value);

    public abstract Node removeFirst();

    public abstract Node removeLast();

    public abstract Node get(int index);

    public abstract boolean set(int index, Object value);

    public abstract boolean insert(int index, Object value);

    public abstract Node remove(int index);

    public abstract int indexOf(Object value);

    public abstract Object find(Object value);

    public abstract boolean removeByValue(Object value);

    public abstract void reverse();

    public abstract void clear();

    public abstract void printList();
}
