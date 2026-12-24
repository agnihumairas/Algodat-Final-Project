package algodat.linkedlist;

/**
 * Doubly linked node holding an Object payload plus previous and next pointers.
 */
public class DoubleNode {
    private Object data;
    private DoubleNode prev;
    private DoubleNode next;

    public DoubleNode(Object data) {
        this(data, null, null);
    }

    public DoubleNode(Object data, DoubleNode prev, DoubleNode next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public DoubleNode getPrev() {
        return prev;
    }

    public void setPrev(DoubleNode prev) {
        this.prev = prev;
    }

    public DoubleNode getNext() {
        return next;
    }

    public void setNext(DoubleNode next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}
