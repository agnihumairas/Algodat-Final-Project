| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | **[ Queue ]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Queue Module

Package: `algodat.queue`

---

## Overview

Upgrades the original unpackaged `StackQueue/Queue.java` into a full Queue ADT family covering singly linked FIFO, doubly linked deque-capable queue, fixed-capacity ring-buffer circular array queue, and FIFO-stable priority queue.

| Class / Interface | Kind | Backing Structure | Key Characteristics |
| :--- | :--- | :--- | :--- |
| `Queue` | Interface | — | FIFO Abstract Data Type contract |
| `LinkedQueue` | Implementation | `SinglyLinkedList` | Unbounded O(1) enqueue/dequeue (preserves legacy `Budi/Sari/Andi` demo) |
| `DoublyLinkedQueue` | Implementation | `DoublyLinkedList` | Unbounded O(1) FIFO plus deque ops (`enqueueFront`, `dequeueRear`, `peekRear`) |
| `CircularArrayQueue` | Implementation | `Object[]` ring buffer | Fixed-capacity O(1) queue using modular wraparound `(idx + 1) % capacity` |
| `PriorityNode` | Node | `data, priority, next` | Stores payload + integer priority (lower value = higher priority) |
| `PriorityQueue` | Implementation | Sorted `PriorityNode` chain | Min-priority insertion with FIFO tie-breaking for equal priorities |

---

## API Reference

### Shared `Queue` Contract

| Signature | Description |
| :--- | :--- |
| `void enqueue(Object data)` | Adds an element at the rear (priority `0` for `PriorityQueue`) |
| `Object dequeue()` | Removes and returns the front element, or `null` if empty |
| `Object peek()` | Inspects the front element without removing it, or `null` if empty |
| `boolean isEmpty()` | Returns `true` when the queue contains no elements |
| `int size()` | Returns current number of queued elements |
| `void clear()` | Removes all elements |
| `void printQueue()` | Prints formatted queue contents |

### Variant-Specific Methods

| Class | Signature | Description |
| :--- | :--- | :--- |
| `DoublyLinkedQueue` | `enqueueFront(Object data)` | Inserts at the front in O(1) |
| `DoublyLinkedQueue` | `dequeueRear()` | Removes and returns the rear element in O(1) |
| `DoublyLinkedQueue` | `peekRear()` | Inspects the rear element in O(1) |
| `DoublyLinkedQueue` | `printReverse()` | Prints elements from rear to front |
| `CircularArrayQueue` | `CircularArrayQueue(int capacity)` | Allocates fixed ring buffer (default capacity `16`) |
| `CircularArrayQueue` | `isFull()` / `getCapacity()` | Checks overflow state and configured capacity |
| `PriorityQueue` | `enqueue(Object data, int priority)` | Inserts in sorted ascending priority order (FIFO tie-break) |
| `PriorityQueue` | `peekPriority()` | Returns front item's priority, or `null` if empty |

---

## Time & Space Complexity

| Operation | `LinkedQueue` | `DoublyLinkedQueue` | `CircularArrayQueue` | `PriorityQueue` |
| :--- | :---: | :---: | :---: | :---: |
| `enqueue` | O(1) | O(1) | O(1) | O(n) |
| `dequeue` | O(1) | O(1) | O(1) | O(1) |
| `peek` | O(1) | O(1) | O(1) | O(1) |
| `enqueueFront` / `dequeueRear` | — | O(1) | — | — |
| Space Complexity | O(n) | O(n) | O(capacity) | O(n) |

---

## Usage Example

```java
import algodat.queue.CircularArrayQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;

Queue line = new LinkedQueue();
line.enqueue("Budi");
line.enqueue("Sari");
line.enqueue("Andi");
Object next = line.dequeue(); // "Budi"

CircularArrayQueue ring = new CircularArrayQueue(4);
ring.enqueue(10);
ring.enqueue(20);
ring.dequeue();
ring.enqueue(30); // wraps seamlessly with modulo arithmetic

PriorityQueue tasks = new PriorityQueue();
tasks.enqueue("Email", 3);
tasks.enqueue("System Crash", 1);
tasks.enqueue("Security Patch", 1);
tasks.dequeue(); // "System Crash" (FIFO tie-break before "Security Patch")
```

## Run Demo

Includes a Palindrome checker combining `LinkedStack` + `LinkedQueue`.

```powershell
java -cp out algodat.demo.QueueDemo
```

---

| [← Stack](STACK.md) | [Home](../README.md) | [Tree →](TREE.md) |
| :--- | :---: | ---: |
