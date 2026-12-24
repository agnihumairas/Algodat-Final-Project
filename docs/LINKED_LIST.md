| [Home](../README.md) | **[ Linked List ]** | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Linked List & OOP Domain Module

Packages: `algodat.linkedlist`, `algodat.oop`

---

## Overview

| Class | Kind | Node Type | Key Characteristics |
| :--- | :--- | :--- | :--- |
| `Entitas` | Base Entity | — | Preserved original entity wrapper with null-safe `equals`/`hashCode` and `toString` |
| `Film`, `Aktor` | Entity Subclasses | — | Preserved domain examples (`tonton()`, `beraksi()`) extending `Entitas` |
| `Node` | Node | `Object data, Node next` | Encapsulated singly linked node with getters/setters |
| `DoubleNode` | Node | `Object data, prev, next` | Standalone doubly linked node (avoids shadowed `next` polymorphism bugs) |
| `LinkedList` | Abstract ADT | `Node` | Holds `protected head, tail, length`, cross-package setters for sorting, abstract CRUD contract |
| `SinglyLinkedList` | Concrete ADT | `Node` | Linear null-terminated list with O(1) `append`, `prepend`, `removeFirst` |
| `CircularSinglyLinkedList` | Concrete ADT | `Node` | Maintains `tail.next == head` in all constructors/ops; uses `do-while` traversal |
| `DoublyLinkedList` | Concrete ADT | `DoubleNode` | O(1) head/tail ops, O(n/2) bidirectional `get`/`set`/`insert`/`remove`, `printReverse` |
| `CircularDoublyLinkedList` | Concrete ADT | `DoubleNode` | Maintains both `tail.next == head` and `head.prev == tail`; `do-while` traversal |

---

## API Reference

### `Node` & `DoubleNode`

| Signature | Description |
| :--- | :--- |
| `Node(Object data)` / `Node(Object data, Node next)` | Creates a singly linked node |
| `getData()` / `setData(Object data)` | Accesses node payload |
| `getNext()` / `setNext(Node next)` | Accesses next pointer |
| `DoubleNode(Object data)` / `DoubleNode(Object data, DoubleNode prev, DoubleNode next)` | Creates a doubly linked node |
| `getPrev()` / `setPrev(DoubleNode prev)` | Accesses previous pointer |

### `LinkedList` (Abstract), `SinglyLinkedList`, `CircularSinglyLinkedList`

| Signature | Description |
| :--- | :--- |
| `getHead()` / `setHead(Node head)` | Read/write list head (used by `algodat.sorting`) |
| `getTail()` / `setTail(Node tail)` | Read/write list tail (used by `algodat.sorting`) |
| `getLength()` / `setLength(int length)` | Read/write cached node count |
| `isEmpty()` | Returns `true` when `length == 0` |
| `append(Object value)` | Inserts at the tail |
| `prepend(Object value)` | Inserts at the head |
| `removeFirst()` / `removeLast()` | Removes and returns head or tail `Node` (or `null` if empty) |
| `get(int index)` | Returns `Node` at index, or `null` if out of bounds |
| `set(int index, Object value)` | Replaces data at index; returns `boolean` |
| `insert(int index, Object value)` | Inserts before `index` (valid `[0, length]`); returns `boolean` |
| `remove(int index)` | Removes and returns `Node` at index (or `null`) |
| `indexOf(Object value)` | First matching index using `Objects.equals`, or `-1` |
| `find(Object value)` | Returns matched payload object or `null` (replaces legacy `cari`) |
| `removeByValue(Object value)` | Deletes first matching node; returns `boolean` (replaces legacy `hapus`) |
| `reverse()` | Reverses links in place while preserving circularity if circular |
| `clear()` | Empties list and resets `head`, `tail`, `length` |
| `printList()` | Prints formatted representation to stdout |
| `verifyInvariant()` *(circular only)* | Verifies `tail.next == head` and node count equals `length` |

### `DoublyLinkedList` & `CircularDoublyLinkedList`

Exposes the same CRUD surface using `DoubleNode`, plus:

| Signature | Description |
| :--- | :--- |
| `printReverse()` | Traverses backwards from `tail` to `head` |
| `verifyInvariant()` *(circular only)* | Verifies both `tail.next == head`, `head.prev == tail`, and symmetric link pointers |

---

## Time & Space Complexity

| Operation | `SinglyLinkedList` | `CircularSinglyLinkedList` | `DoublyLinkedList` | `CircularDoublyLinkedList` |
| :--- | :---: | :---: | :---: | :---: |
| `append` / `prepend` | O(1) | O(1) | O(1) | O(1) |
| `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `removeLast` | O(n) | O(n) | O(1) | O(1) |
| `get` / `set` | O(n) | O(n) | O(n/2) | O(n/2) |
| `insert` / `remove` (middle) | O(n) | O(n) | O(n/2) | O(n/2) |
| `find` / `indexOf` / `removeByValue` | O(n) | O(n) | O(n) | O(n) |
| `reverse` | O(n) | O(n) | O(n) | O(n) |
| Space Complexity | O(n) | O(n) | O(n) | O(n) |

---

## Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.oop.Aktor;
import algodat.oop.Film;

SinglyLinkedList daftarFilm = new SinglyLinkedList();
daftarFilm.append(new Film("Interstellar"));
daftarFilm.append(new Film("Inception"));
daftarFilm.append(new Aktor("Anne Hathaway"));
daftarFilm.removeByValue(new Aktor("Anne Hathaway"));
daftarFilm.printList(); // Interstellar -> Inception -> null

CircularDoublyLinkedList ring = new CircularDoublyLinkedList("A");
ring.append("B");
ring.append("C");
ring.printList();       // A <-> B <-> C <-> (back to head: A)
ring.printReverse();    // C <-> B <-> A <-> (back to tail: C)
boolean ok = ring.verifyInvariant(); // true
```

## Run Demo

```powershell
java -cp out algodat.demo.LinkedListDemo
```

---

| [← Home](../README.md) | [Home](../README.md) | [Sorting →](SORTING.md) |
| :--- | :---: | ---: |
