package algodat.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Array-backed binary Heap Tree configurable as a Min-Heap or Max-Heap.
 * Dynamically resizes its {@code int[]} storage, supports O(n) Floyd
 * {@link #buildHeap(int[])}, and exposes all four classic tree traversals.
 */
public class HeapTree {
    private static final int DEFAULT_CAPACITY = 16;

    private final boolean minHeap;
    private int[] heap;
    private int size;

    public HeapTree() {
        this(true, DEFAULT_CAPACITY);
    }

    public HeapTree(boolean minHeap) {
        this(minHeap, DEFAULT_CAPACITY);
    }

    public HeapTree(boolean minHeap, int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive, got: " + initialCapacity);
        }
        this.minHeap = minHeap;
        this.heap = new int[initialCapacity];
        this.size = 0;
    }

    public boolean isMinHeap() {
        return minHeap;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
    }

    public int[] toArray() {
        return Arrays.copyOf(heap, size);
    }

    private boolean hasPriority(int a, int b) {
        return minHeap ? a < b : a > b;
    }

    private void ensureCapacity(int required) {
        if (required <= heap.length) {
            return;
        }
        int newCap = Math.max(heap.length * 2, required);
        heap = Arrays.copyOf(heap, newCap);
    }

    private void swap(int i, int j) {
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    private void siftUp(int index) {
        int curr = index;
        while (curr > 0) {
            int parent = (curr - 1) / 2;
            if (hasPriority(heap[curr], heap[parent])) {
                swap(curr, parent);
                curr = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int curr = index;
        while (true) {
            int left = 2 * curr + 1;
            int right = 2 * curr + 2;
            int target = curr;

            if (left < size && hasPriority(heap[left], heap[target])) {
                target = left;
            }
            if (right < size && hasPriority(heap[right], heap[target])) {
                target = right;
            }
            if (target == curr) {
                break;
            }
            swap(curr, target);
            curr = target;
        }
    }

    public void insert(int value) {
        ensureCapacity(size + 1);
        heap[size] = value;
        siftUp(size);
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("HeapTree is empty");
        }
        return heap[0];
    }

    public int extractRoot() {
        if (isEmpty()) {
            throw new IllegalStateException("HeapTree is empty");
        }
        int root = heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            siftDown(0);
        }
        return root;
    }

    /**
     * Builds the heap from an arbitrary array in O(n) time using bottom-up heapify.
     */
    public void buildHeap(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        this.heap = Arrays.copyOf(values, Math.max(DEFAULT_CAPACITY, values.length));
        this.size = values.length;
        for (int i = (size / 2) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    public List<Integer> preorder() {
        List<Integer> result = new ArrayList<>();
        preorderHelper(0, result);
        return result;
    }

    private void preorderHelper(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        result.add(heap[index]);
        preorderHelper(2 * index + 1, result);
        preorderHelper(2 * index + 2, result);
    }

    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorderHelper(0, result);
        return result;
    }

    private void inorderHelper(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        inorderHelper(2 * index + 1, result);
        result.add(heap[index]);
        inorderHelper(2 * index + 2, result);
    }

    public List<Integer> postorder() {
        List<Integer> result = new ArrayList<>();
        postorderHelper(0, result);
        return result;
    }

    private void postorderHelper(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        postorderHelper(2 * index + 1, result);
        postorderHelper(2 * index + 2, result);
        result.add(heap[index]);
    }

    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            result.add(heap[i]);
        }
        return result;
    }

    public void printPreorder() {
        System.out.println("Preorder   : " + preorder());
    }

    public void printInorder() {
        System.out.println("Inorder    : " + inorder());
    }

    public void printPostorder() {
        System.out.println("Postorder  : " + postorder());
    }

    public void printLevelOrder() {
        System.out.println("Level-Order: " + levelOrder());
    }

    @Override
    public String toString() {
        return (minHeap ? "MinHeap" : "MaxHeap") + levelOrder();
    }
}
