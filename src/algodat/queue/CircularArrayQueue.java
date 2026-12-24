package algodat.queue;

/**
 * Fixed-capacity ring-buffer {@link Queue} using modular arithmetic wraparound.
 * All operations (enqueue, dequeue, peek, isEmpty, isFull, size) run in O(1) time.
 */
public class CircularArrayQueue implements Queue {
    private static final int DEFAULT_CAPACITY = 16;

    private final Object[] buffer;
    private int front;
    private int rear;
    private int count;

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive, got: " + capacity);
        }
        this.buffer = new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.count = 0;
    }

    public int getCapacity() {
        return buffer.length;
    }

    public boolean isFull() {
        return count == buffer.length;
    }

    @Override
    public void enqueue(Object data) {
        if (isFull()) {
            throw new IllegalStateException("CircularArrayQueue is full (capacity=" + buffer.length + ")");
        }
        buffer[rear] = data;
        rear = (rear + 1) % buffer.length;
        count++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            return null;
        }
        Object item = buffer[front];
        buffer[front] = null;
        front = (front + 1) % buffer.length;
        count--;
        return item;
    }

    @Override
    public Object peek() {
        return isEmpty() ? null : buffer[front];
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void clear() {
        for (int i = 0; i < buffer.length; i++) {
            buffer[i] = null;
        }
        front = 0;
        rear = 0;
        count = 0;
    }

    @Override
    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "CircularArrayQueue (empty, capacity=" + buffer.length + ")";
        }
        StringBuilder sb = new StringBuilder("CircularArrayQueue [");
        for (int i = 0; i < count; i++) {
            int idx = (front + i) % buffer.length;
            sb.append(buffer[idx]);
            if (i < count - 1) {
                sb.append(", ");
            }
        }
        sb.append("] (front=").append(front)
                .append(", rear=").append(rear)
                .append(", size=").append(count)
                .append('/').append(buffer.length).append(')');
        return sb.toString();
    }
}
