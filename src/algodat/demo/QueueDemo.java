package algodat.demo;

import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

/**
 * Demonstrates all four Queue implementations plus a Stack+Queue Palindrome checker.
 */
public final class QueueDemo {
    private QueueDemo() {
    }

    public static boolean isPalindrome(String input) {
        String normalized = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        Stack stack = new LinkedStack();
        Queue queue = new LinkedQueue();

        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }
        while (!stack.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  QUEUE VARIANTS & PALINDROME DEMO");
        System.out.println("========================================");

        // 1. Preserved original MainQueue scenario
        System.out.println("\n[1] LinkedQueue (original MainQueue demo):");
        Queue antrian = new LinkedQueue();
        antrian.enqueue("Budi");
        antrian.enqueue("Sari");
        antrian.enqueue("Andi");
        antrian.printQueue();
        Object served = antrian.dequeue();
        System.out.println("Dipanggil: " + served);
        antrian.printQueue();
        require("Budi".equals(served) && antrian.size() == 2, "LinkedQueue FIFO mismatch");

        // 2. DoublyLinkedQueue (FIFO + Deque)
        System.out.println("\n[2] DoublyLinkedQueue (FIFO + Deque operations):");
        DoublyLinkedQueue dlq = new DoublyLinkedQueue();
        dlq.enqueue("Middle");
        dlq.enqueueFront("VIP-Front");
        dlq.enqueue("Back");
        dlq.printQueue();
        System.out.print("Reverse: ");
        dlq.printReverse();
        System.out.println("dequeueRear()=" + dlq.dequeueRear() + ", peek()=" + dlq.peek());
        dlq.printQueue();

        // 3. CircularArrayQueue wraparound
        System.out.println("\n[3] CircularArrayQueue (capacity=4 wraparound):");
        CircularArrayQueue caq = new CircularArrayQueue(4);
        caq.enqueue(10);
        caq.enqueue(20);
        caq.enqueue(30);
        caq.dequeue();
        caq.dequeue();
        caq.enqueue(40);
        caq.enqueue(50);
        caq.enqueue(60); // wraps around to index 0
        caq.printQueue();
        require(caq.isFull() && caq.peek().equals(30), "CircularArrayQueue wraparound mismatch");
        try {
            caq.enqueue(70);
            throw new AssertionError("Expected IllegalStateException when full");
        } catch (IllegalStateException e) {
            System.out.println("  Caught full-queue guard: " + e.getMessage());
        }

        // 4. PriorityQueue (lower number = higher priority, FIFO tie-breaking)
        System.out.println("\n[4] PriorityQueue (min-priority with FIFO tie-breaking):");
        PriorityQueue pq = new PriorityQueue();
        pq.enqueue("Email", 3);
        pq.enqueue("System Crash", 1);
        pq.enqueue("Bug Fix", 2);
        pq.enqueue("Security Patch", 1);
        pq.printQueue();
        String first = (String) pq.dequeue();
        String second = (String) pq.dequeue();
        System.out.println("Dequeued order: " + first + ", " + second);
        require("System Crash".equals(first) && "Security Patch".equals(second), "PriorityQueue stability mismatch");

        // 5. Palindrome checker using LinkedStack + LinkedQueue
        System.out.println("\n[5] Palindrome Checker (LinkedStack + LinkedQueue):");
        String[] candidates = {"Katak", "Kasur ini rusak", "A man, a plan, a canal: Panama", "Algodat"};
        boolean[] expected = {true, true, true, false};
        for (int i = 0; i < candidates.length; i++) {
            boolean result = isPalindrome(candidates[i]);
            System.out.printf("  %-32s -> %s%n", "\"" + candidates[i] + "\"", result ? "PALINDROME" : "not palindrome");
            require(result == expected[i], "Palindrome check failed for: " + candidates[i]);
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
