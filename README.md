| **[ Home ]** | [Linked List](docs/LINKED_LIST.md) | [Sorting](docs/SORTING.md) | [Stack](docs/STACK.md) | [Queue](docs/QUEUE.md) | [Tree](docs/TREE.md) | [Graph](docs/GRAPH.md) | [Technical Report](docs/TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Algodat — Java 17+ Algorithms & Data Structures Library

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-brightgreen)
![Architecture](https://img.shields.io/badge/Packaging-Modular%20JAR-blue)
![Documentation](https://img.shields.io/badge/Docs-Tabbed%20API%20Reference-informational)

**Algodat** is a clean, packaged, zero-dependency Java 17+ library implementing foundational Abstract Data Types (ADTs), data structures, linked-list sorting algorithms, expression evaluation, hierarchical trees, and graph algorithms — refactored from a Semester 3 Algorithms & Data Structures coursework repository while preserving its original domain entities (`Entitas`, `Film`, `Aktor`) and classic sample cases.

---

## Module Index

| Package | Classes | Documentation | Demo Runner |
| :--- | :--- | :--- | :--- |
| `algodat.oop` | `Entitas`, `Film`, `Aktor` | [Linked List](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| `algodat.linkedlist` | `Node`, `DoubleNode`, `LinkedList` *(abstract)*, `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList` | [Linked List](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| `algodat.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `SortSupport` *(internal)* | [Sorting](docs/SORTING.md) | `algodat.demo.SortingDemo` |
| `algodat.stack` | `Stack` *(interface)*, `LinkedStack`, `InfixToPostfix` | [Stack](docs/STACK.md) | `algodat.demo.StackDemo` |
| `algodat.queue` | `Queue` *(interface)*, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` | [Queue](docs/QUEUE.md) | `algodat.demo.QueueDemo` |
| `algodat.tree` | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` | [Tree](docs/TREE.md) | `algodat.demo.TreeDemo` |
| `algodat.graph` | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` | [Graph](docs/GRAPH.md) | `algodat.demo.GraphDemo` |
| `algodat.demo` | `LinkedListDemo`, `SortingDemo`, `StackDemo`, `QueueDemo`, `TreeDemo`, `GraphDemo`, `AllDemos` | [Technical Report](docs/TECHNICAL_REPORT.md) | `algodat.demo.AllDemos` |

---

## Repository Structure

```text
ALGODAT SEM 3/
├── .gitignore
├── README.md
├── docs/
│   ├── LINKED_LIST.md
│   ├── SORTING.md
│   ├── STACK.md
│   ├── QUEUE.md
│   ├── TREE.md
│   ├── GRAPH.md
│   └── TECHNICAL_REPORT.md
└── src/
    └── algodat/
        ├── oop/
        │   ├── Entitas.java
        │   ├── Film.java
        │   └── Aktor.java
        ├── linkedlist/
        │   ├── Node.java
        │   ├── DoubleNode.java
        │   ├── LinkedList.java
        │   ├── SinglyLinkedList.java
        │   ├── CircularSinglyLinkedList.java
        │   ├── DoublyLinkedList.java
        │   └── CircularDoublyLinkedList.java
        ├── sorting/
        │   ├── SortSupport.java
        │   ├── BubbleSort.java
        │   ├── SelectionSort.java
        │   ├── InsertionSort.java
        │   ├── MergeSort.java
        │   └── QuickSort.java
        ├── stack/
        │   ├── Stack.java
        │   ├── LinkedStack.java
        │   └── InfixToPostfix.java
        ├── queue/
        │   ├── Queue.java
        │   ├── LinkedQueue.java
        │   ├── DoublyLinkedQueue.java
        │   ├── CircularArrayQueue.java
        │   ├── PriorityNode.java
        │   └── PriorityQueue.java
        ├── tree/
        │   ├── TreeNode.java
        │   ├── BinaryTree.java
        │   ├── BinarySearchTree.java
        │   └── HeapTree.java
        ├── graph/
        │   ├── Edge.java
        │   ├── Graph.java
        │   ├── CycleDetection.java
        │   ├── MST.java
        │   └── Dijkstra.java
        └── demo/
            ├── LinkedListDemo.java
            ├── SortingDemo.java
            ├── StackDemo.java
            ├── QueueDemo.java
            ├── TreeDemo.java
            ├── GraphDemo.java
            └── AllDemos.java
```

---

## Quick Start

### Windows (PowerShell)

```powershell
# 1. Compile all sources to out/
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -d out $files

# 2. Run all demos sequentially
java -cp out algodat.demo.AllDemos

# 3. Run a single module demo (example: GraphDemo)
java -cp out algodat.demo.GraphDemo

# 4. Package into out/algodat.jar (avoiding nested JAR) and run from JAR
if (Test-Path out/algodat.jar) { Remove-Item out/algodat.jar }
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

### Linux / macOS (Bash)

```bash
# 1. Compile all sources to out/
javac -Xlint:all -d out $(find src -name '*.java')

# 2. Run all demos sequentially
java -cp out algodat.demo.AllDemos

# 3. Run a single module demo (example: TreeDemo)
java -cp out algodat.demo.TreeDemo

# 4. Package into out/algodat.jar (avoiding nested JAR) and run from JAR
rm -f out/algodat.jar
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

| Prev: — | **[ Home ]** | [Linked List →](docs/LINKED_LIST.md) |
| :--- | :---: | ---: |
