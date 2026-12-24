package algodat.queue;

/**
 * Node for {@link PriorityQueue} storing an Object payload, an integer priority
 * (lower value = higher priority), and a reference to the next node.
 */
public class PriorityNode {
    private Object data;
    private int priority;
    private PriorityNode next;

    public PriorityNode(Object data, int priority) {
        this(data, priority, null);
    }

    public PriorityNode(Object data, int priority, PriorityNode next) {
        this.data = data;
        this.priority = priority;
        this.next = next;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public PriorityNode getNext() {
        return next;
    }

    public void setNext(PriorityNode next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return data + "(p=" + priority + ")";
    }
}
