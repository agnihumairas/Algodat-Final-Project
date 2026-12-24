| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | **[ Graph ]** | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Graph Algorithms Module

Package: `algodat.graph`

---

## Overview

Implements a versatile Graph ADT supporting all four combinations of **(directed | undirected) × (weighted | unweighted)** graphs with strict `addEdge` overload validation, cycle detection (including undirected self-loops and parallel edges), Minimum Spanning Trees (Kruskal & Prim), and Dijkstra's shortest paths.

| Class | Responsibility | Key Algorithms / Features |
| :--- | :--- | :--- |
| `Edge` | Weighted edge model | Implements `Comparable<Edge>` sorted by ascending weight |
| `Graph` | Graph ADT | Adjacency list + unique edge list; strict weighted/unweighted `addEdge` validation |
| `CycleDetection` | Cycle detection | 3-state DFS (directed); parent-tracking DFS with self-loop & parallel-edge handling (undirected) |
| `MST` | Minimum Spanning Tree | Kruskal (path-compressed union-by-rank Disjoint Set) + Prim (min-heap PQ) + `printMST` |
| `Dijkstra` | Shortest paths | Min-heap PQ, negative-weight guard, stale-entry skipping, path reconstruction |

---

## API Reference

### `Edge` & `Graph`

| Signature | Description |
| :--- | :--- |
| `Edge(int source, int destination)` / `Edge(int source, int destination, double weight)` | Creates edge (unweighted defaults to `1.0`) |
| `Graph(int vertices, boolean directed, boolean weighted)` | Creates graph for any of the 4 type combinations |
| `void addEdge(int src, int dest)` | Unweighted graphs only; throws `IllegalStateException` if weighted |
| `void addEdge(int src, int dest, double weight)` | Weighted graphs only; throws `IllegalStateException` if unweighted |
| `getNeighbors(int vertex)` / `getAdjacencyList()` / `getEdges()` | Returns unmodifiable views (`edges` lists each undirected edge once) |
| `getVertices()` / `isDirected()` / `isWeighted()` / `printGraph()` | Metadata and formatted display |

### `CycleDetection`, `MST`, `Dijkstra`

| Class | Signature | Description |
| :--- | :--- | :--- |
| `CycleDetection` | `public static boolean hasCycle(Graph graph)` | Returns `true` if graph contains any cycle |
| `MST` | `public static List<Edge> kruskal(Graph graph)` | Computes MST / MSF on undirected weighted graph |
| `MST` | `public static List<Edge> prim(Graph graph)` / `prim(Graph graph, int start)` | Computes MST / MSF via min-heap priority queue |
| `MST` | `public static double totalWeight(List<Edge> mstEdges)` | Sums edge weights |
| `MST` | `public static void printMST(String algorithmName, List<Edge> mstEdges)` | Formats MST edges and total weight |
| `Dijkstra` | `public static Result shortestPaths(Graph graph, int source)` | Rejects negative weights; returns `Result` with `getDistance(v)`, `getPath(v)`, `isReachable(v)`, `printResults()` |

---

## Time & Space Complexity

| Algorithm | Time Complexity | Space Complexity | Notes |
| :--- | :---: | :---: | :--- |
| `Graph.addEdge` | O(1) amortized | O(V + E) total | Stores unique edge list + adjacency list |
| `CycleDetection.hasCycle` | O(V + E) | O(V) | Handles self-loops & parallel edges |
| `MST.kruskal` | O(E log E) | O(V + E) | Path compression + union by rank |
| `MST.prim` | O((V + E) log V) | O(V + E) | Handles disconnected graphs (MSF) |
| `Dijkstra.shortestPaths` | O((V + E) log V) | O(V + E) | Skips stale PQ entries; non-negative weights |

---

## Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

Graph g = new Graph(4, false, true);
g.addEdge(0, 1, 4);
g.addEdge(0, 2, 3);
g.addEdge(1, 2, 1);
g.addEdge(1, 3, 2);

boolean hasCycle = CycleDetection.hasCycle(g);     // true
List<Edge> k = MST.kruskal(g);                     // total weight = 6
List<Edge> p = MST.prim(g);                        // total weight = 6
Dijkstra.Result sp = Dijkstra.shortestPaths(g, 0);
List<Integer> path = sp.getPath(3);                // [0, 2, 1, 3], dist = 6
```

## Run Demo

```powershell
java -cp out algodat.demo.GraphDemo
```

---

| [← Tree](TREE.md) | [Home](../README.md) | [Technical Report →](TECHNICAL_REPORT.md) |
| :--- | :---: | ---: |
