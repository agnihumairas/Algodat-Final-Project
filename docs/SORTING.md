| [Home](../README.md) | [Linked List](LINKED_LIST.md) | **[ Sorting ]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Linked List Sorting Module

Package: `algodat.sorting`

---

## Overview

All sorting algorithms operate directly on `algodat.linkedlist.LinkedList` instances by relinking `Node` references (not copying into arrays) and updating `head`, `tail`, and `length` across packages using `setHead`, `setTail`, and `setLength`.

| Class | Strategy | Stable | Circular-Safe |
| :--- | :--- | :---: | :---: |
| `BubbleSort` | Repeated adjacent node swaps with early-exit flag | Yes | Yes |
| `SelectionSort` | Extracts minimum node from unsorted remainder to output tail | No | Yes |
| `InsertionSort` | Inserts each node into its ordered position in a sorted chain | Yes | Yes |
| `MergeSort` | Top-down divide-and-conquer using slow/fast middle split | Yes | Yes |
| `QuickSort` | 3-way node partition (`less`, `equal`, `greater`) around head pivot | Yes | Yes |
| `SortSupport` *(package-private)* | Breaks/restores circular links and performs warning-free comparisons | — | — |

---

## API Reference

| Class | Method Signature | Description |
| :--- | :--- | :--- |
| `BubbleSort` | `public static void sort(LinkedList list)` | Relinks adjacent out-of-order nodes; stops early if a pass performs zero swaps |
| `SelectionSort` | `public static void sort(LinkedList list)` | Repeatedly detaches minimum node and appends to the sorted chain |
| `InsertionSort` | `public static void sort(LinkedList list)` | Re-inserts every node into the correct slot of a growing sorted chain |
| `MergeSort` | `public static void sort(LinkedList list)` | Recursively splits at middle node and merges sorted sub-chains |
| `QuickSort` | `public static void sort(LinkedList list)` | 3-way partitions around pivot, handling duplicate keys efficiently |

### Circular List Handling

Before sorting, `SortSupport.prepare(list)` detects circularity (`CircularSinglyLinkedList` or `tail.getNext() == head`) and temporarily breaks `tail.next` to `null`. After sorting, `SortSupport.finalizeList(list, newHead, circular)` calls `setHead`, recomputes `tail` and `length`, and restores `tail.next = head` when `circular` is `true`.

### Comparison Rules

`SortSupport.compare(a, b)` compares `null` first, `Integer` pairs directly, mixed `Number` values via `Double.compare`, same-class `Comparable` objects via `compareTo`, and falls back to `String.valueOf` comparison otherwise — producing zero unchecked compiler warnings.

---

## Time & Space Complexity

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
| :--- | :---: | :---: | :---: | :---: |
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(log n) *(stack)* |
| `QuickSort` *(3-way)* | O(n log n) | O(n log n) | O(n²) | O(log n) avg *(stack)* |

---

## Usage Example

```java
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;

SinglyLinkedList numbers = new SinglyLinkedList();
for (int v : new int[]{64, 34, 25, 12, 22, 11, 90}) {
    numbers.append(v);
}
MergeSort.sort(numbers);
numbers.printList(); // 11 -> 12 -> 22 -> 25 -> 34 -> 64 -> 90 -> null

CircularSinglyLinkedList ring = new CircularSinglyLinkedList();
for (int v : new int[]{38, 27, 43, 3, 9}) {
    ring.append(v);
}
QuickSort.sort(ring);
ring.printList(); // 3 -> 9 -> 27 -> 38 -> 43 -> (back to head: 3)
```

## Run Demo

```powershell
java -cp out algodat.demo.SortingDemo
```

---

| [← Linked List](LINKED_LIST.md) | [Home](../README.md) | [Stack →](STACK.md) |
| :--- | :---: | ---: |
