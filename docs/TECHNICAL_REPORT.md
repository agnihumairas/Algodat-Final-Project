| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[ Technical Report ]** |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Algodat — Technical Report

## 1. ADT & Library Architecture

**Algodat** organizes all Algorithms & Data Structures into cohesive, zero-dependency Java 17+ packages under `src/algodat/`:

- **Encapsulation & Cross-Package Reuse**: Abstract ADTs (`LinkedList`, `Stack`, `Queue`) separate public contracts from concrete node- or array-backed implementations.
- **Composition Over Duplication**: `LinkedStack` and `LinkedQueue` compose `SinglyLinkedList`, `DoublyLinkedQueue` composes `DoublyLinkedList`, and `BinaryTree`/`BinarySearchTree` reuse `LinkedQueue` for BFS/level-order operations.
- **Sorting Across Packages**: `algodat.sorting` operates purely through `LinkedList`'s public `getHead`/`setHead`/`getTail`/`setTail`/`getLength`/`setLength` accessors, relinking nodes in place and preserving circularity when invoked on `CircularSinglyLinkedList`.
- **Domain Preservation**: Original repository entities (`Entitas`, `Film`, `Aktor`) and classic sample scenarios (`Interstellar`/`Inception`/`Anne Hathaway`, `( 3 + 4 ) * 2`, `10 - 2 * 3`, `Budi`/`Sari`/`Andi`) are preserved cleanly under `algodat.oop` and `algodat.demo`.

### Package Dependency Diagram

```mermaid
flowchart TD
    demo["algodat.demo"] --> oop["algodat.oop"]
    demo --> ll["algodat.linkedlist"]
    demo --> sort["algodat.sorting"]
    demo --> stk["algodat.stack"]
    demo --> que["algodat.queue"]
    demo --> tree["algodat.tree"]
    demo --> graph["algodat.graph"]

    sort --> ll
    stk --> ll
    que --> ll
    tree --> que
```

---

## 2. Full Big-O Complexity Summary Matrix

| Module | Structure / Algorithm | Insert / Add | Remove / Extract | Access / Search | Space |
| :--- | :--- | :---: | :---: | :---: | :---: |
| Linked List | `SinglyLinkedList` | O(1) ends / O(n) mid | O(1) head / O(n) tail,mid | O(n) | O(n) |
| Linked List | `CircularSinglyLinkedList` | O(1) ends / O(n) mid | O(1) head / O(n) tail,mid | O(n) | O(n) |
| Linked List | `DoublyLinkedList` | O(1) ends / O(n/2) mid | O(1) ends / O(n/2) mid | O(n/2) | O(n) |
| Linked List | `CircularDoublyLinkedList` | O(1) ends / O(n/2) mid | O(1) ends / O(n/2) mid | O(n/2) | O(n) |
| Sorting | `BubbleSort` | — | — | O(n) best / O(n²) avg,worst | O(1) |
| Sorting | `SelectionSort` | — | — | O(n²) all cases | O(1) |
| Sorting | `InsertionSort` | — | — | O(n) best / O(n²) avg,worst | O(1) |
| Sorting | `MergeSort` | — | — | O(n log n) all cases | O(log n) |
| Sorting | `QuickSort` *(3-way)* | — | — | O(n log n) avg / O(n²) worst | O(log n) |
| Stack | `LinkedStack` | O(1) push | O(1) pop | O(1) peek | O(n) |
| Stack | `InfixToPostfix` | — | — | O(n) convert & eval | O(n) |
| Queue | `LinkedQueue` | O(1) | O(1) | O(1) peek | O(n) |
| Queue | `DoublyLinkedQueue` | O(1) both ends | O(1) both ends | O(1) front/rear | O(n) |
| Queue | `CircularArrayQueue` | O(1) | O(1) | O(1) peek | O(cap) |
| Queue | `PriorityQueue` *(sorted list)* | O(n) | O(1) | O(1) peek | O(n) |
| Tree | `BinaryTree` | O(n) level-order | — | O(n) traversal | O(n) |
| Tree | `BinarySearchTree` | O(log n) avg / O(n) worst | O(log n) avg / O(n) worst | O(log n) avg / O(n) worst | O(n) |
| Tree | `HeapTree` | O(log n) | O(log n) | O(1) peek / O(n) `buildHeap` | O(n) |
| Graph | `CycleDetection` | — | — | O(V + E) | O(V) |
| Graph | `MST.kruskal` | — | — | O(E log E) | O(V + E) |
| Graph | `MST.prim` | — | — | O((V + E) log V) | O(V + E) |
| Graph | `Dijkstra.shortestPaths` | — | — | O((V + E) log V) | O(V + E) |

---

## 3. Testing & Evaluation Matrix

Each demo runner executes built-in assertions (`require(...)`) verifying behavioral invariants and error guards in addition to formatted console traces.

| Test Area | Verification Cases | Expected Outcome | Status |
| :--- | :--- | :--- | :---: |
| OOP & Singly List | `Entitas`/`Film`/`Aktor` find & delete, CRUD, `reverse` | Matches preserved original output; `head`/`tail` consistent | PASS |
| Circular Lists | `CircularSinglyLinkedList` & `CircularDoublyLinkedList` `verifyInvariant()` | `tail.next == head` (and `head.prev == tail`) after every op | PASS |
| Sorting (5 algos) | Unsorted, duplicates, sorted, reverse, single, empty, Strings, circular list | Sorted ascending, exact length/tail, circular invariant intact | PASS |
| Stack & Expressions | `LinkedStack` ops, `( 3 + 4 ) * 2`, `10 - 2 * 3`, `(8+2)*5-4/2`, `2^3^2`, bad paren, `/0` | Results `14, 4, 48, 512`; invalid inputs throw explicit exceptions | PASS |
| Queues & Palindrome | `LinkedQueue` FIFO, `DoublyLinkedQueue` deque, `CircularArrayQueue` wraparound & full guard, `PriorityQueue` FIFO tie-break, Palindrome checker | Correct order, wraparound, stability, and palindrome verdicts | PASS |
| Trees | `BinaryTree` 4 traversals, `BST` leaf/1-child/2-children deletes, `HeapTree` O(n) `buildHeap`, dynamic resize | Sorted BST inorder after all deletes; sorted MinHeap extraction | PASS |
| Graph Algorithms | 4 graph modes + overload guards, directed/undirected cycles + self-loop + parallel edges, Kruskal vs Prim weight, Dijkstra paths/unreachable/negative guard | `Kruskal == Prim`, exact shortest paths, all guards throw | PASS |

---

## 4. Packaging Instructions

### Build & Run from JAR (PowerShell)

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if (Test-Path out) { Remove-Item -Recurse -Force out }
javac -Xlint:all -d out $files
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

### Build & Run from JAR (Bash)

```bash
rm -rf out
javac -Xlint:all -d out $(find src -name '*.java')
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

> **Note**: Remove any previous `out/algodat.jar` before running `jar cf out/algodat.jar -C out .` so the JAR never contains a nested copy of itself.

---

| [← Graph](GRAPH.md) | [Home](../README.md) | Next: — |
| :--- | :---: | ---: |
