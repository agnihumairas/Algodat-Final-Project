| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[ Tree ]** | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Tree Module

Package: `algodat.tree`

---

## Overview

Provides node-based and array-based hierarchical data structures with all four classic traversals (**Preorder**, **Inorder**, **Postorder**, and **Level-Order**). `BinaryTree` and `BinarySearchTree` directly reuse `algodat.queue.LinkedQueue` for breadth-first operations.

| Class | Representation | Ordering Rule | Key Capabilities |
| :--- | :--- | :--- | :--- |
| `TreeNode` | `int data, left, right` | — | Encapsulated binary tree node |
| `BinaryTree` | Linked `TreeNode` | Complete level-order fill | Level-order insert, height, size, 4 traversals |
| `BinarySearchTree` | Linked `TreeNode` | `left < node < right` | Insert, search, min/max, 3-case delete (leaf/1-child/2-children), 4 traversals |
| `HeapTree` | Dynamic `int[]` | Configurable Min or Max heap | Dynamic resize, `insert`, `peek`, `extractRoot`, O(n) `buildHeap`, 4 traversals |

---

## API Reference

### `BinaryTree`

| Signature | Description |
| :--- | :--- |
| `void insert(int value)` | Inserts at first open level-order slot using `LinkedQueue` |
| `int height()` / `int size()` / `boolean isEmpty()` | Tree metrics |
| `void clear()` | Empties tree |
| `List<Integer> preorder()` / `inorder()` / `postorder()` / `levelOrder()` | Returns traversal order as a list |
| `printPreorder()` / `printInorder()` / `printPostorder()` / `printLevelOrder()` | Prints traversal output |

### `BinarySearchTree`

| Signature | Description |
| :--- | :--- |
| `boolean insert(int value)` | Inserts unique key; returns `false` if duplicate |
| `boolean search(int value)` / `TreeNode findNode(int value)` | Searches BST in O(h) time |
| `Integer findMin()` / `Integer findMax()` | Returns smallest/largest key, or `null` if empty |
| `boolean delete(int value)` | Deletes leaf, 1-child, or 2-child node (via inorder successor) |
| `height()` / `size()` / `isEmpty()` / `clear()` | Tree metrics and reset |
| `preorder()` / `inorder()` / `postorder()` / `levelOrder()` (+ `print*`) | All four traversals (`inorder()` is strictly sorted) |

### `HeapTree`

| Signature | Description |
| :--- | :--- |
| `HeapTree()` / `HeapTree(boolean minHeap)` / `HeapTree(boolean minHeap, int initialCapacity)` | Configures Min-Heap (`true`) or Max-Heap (`false`) |
| `void insert(int value)` | Inserts with automatic array doubling and sift-up |
| `int peek()` | Returns root element without removing (throws if empty) |
| `int extractRoot()` | Removes and returns min/max root with sift-down |
| `void buildHeap(int[] values)` | Floyd bottom-up heap construction in O(n) time |
| `int[] toArray()` / `size()` / `isEmpty()` / `isMinHeap()` / `clear()` | Inspection and state helpers |
| `preorder()` / `inorder()` / `postorder()` / `levelOrder()` (+ `print*`) | Traverses implicit binary tree indices |

---

## Time & Space Complexity

| Operation | `BinaryTree` | `BinarySearchTree` (avg / worst) | `HeapTree` |
| :--- | :---: | :---: | :---: |
| `insert` | O(n) | O(log n) / O(n) | O(log n) amortized |
| `search` | O(n) | O(log n) / O(n) | O(n) |
| `delete` / `extractRoot` | — | O(log n) / O(n) | O(log n) |
| `findMin` / `findMax` / `peek` | — | O(log n) / O(n) | O(1) *(root only)* |
| `buildHeap` | — | — | O(n) |
| Any Traversal | O(n) | O(n) | O(n) |
| Space Complexity | O(n) | O(n) | O(n) |

---

## Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.HeapTree;

BinarySearchTree bst = new BinarySearchTree();
for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
    bst.insert(v);
}
bst.delete(50);          // 2-children delete using inorder successor (60)
bst.printInorder();      // [20, 30, 40, 60, 70, 80]

HeapTree minHeap = new HeapTree(true);
minHeap.buildHeap(new int[]{40, 10, 30, 50, 20});
int smallest = minHeap.extractRoot(); // 10
```

## Run Demo

```powershell
java -cp out algodat.demo.TreeDemo
```

---

| [← Queue](QUEUE.md) | [Home](../README.md) | [Graph →](GRAPH.md) |
| :--- | :---: | ---: |
