package algodat.queue;

/**
 * Sorted linked-list {@link Queue} ordered by integer priority where a smaller
 * numeric value represents higher priority (min-priority convention).
 * Equal-priority items preserve FIFO insertion order.
 */
public class PriorityQueue implements Queue {
    private PriorityNode front;
    private int count;

    public PriorityQueue() {
        this.front = null;
        this.count = 0;
    }

    /**
     * Enqueues with default priority 0 (FIFO among default-priority items).
     */
    @Override
    public void enqueue(Object data) {
        enqueue(data, 0);
    }

    /**
     * Inserts {@code data} according to {@code priority} in O(n) time.
     * Lower integer values are dequeued first.
     */
    public void enqueue(Object data, int priority) {
        PriorityNode newNode = new PriorityNode(data, priority);
        if (front == null || priority < front.getPriority()) {
            newNode.setNext(front);
            front = newNode;
        } else {
            PriorityNode curr = front;
            while (curr.getNext() != null && curr.getNext().getPriority() <= priority) {
                curr = curr.getNext();
            }
            newNode.setNext(curr.getNext());
            curr.setNext(newNode);
        }
        count++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            return null;
        }
        Object data = front.getData();
        front = front.getNext();
        count--;
        return data;
    }

    @Override
    public Object peek() {
        return isEmpty() ? null : front.getData();
    }

    public Integer peekPriority() {
        return isEmpty() ? null : front.getPriority();
    }

    @Override
    public boolean isEmpty() {
        return front == null;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void clear() {
        front = null;
        count = 0;
    }

    @Override
    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "PriorityQueue (empty)";
        }
        StringBuilder sb = new StringBuilder("PriorityQueue (front -> rear): ");
        PriorityNode curr = front;
        while (curr != null) {
            sb.append(curr).append(" -> ");
            curr = curr.getNext();
        }
        sb.append("null");
        return sb.toString();
    }
}
