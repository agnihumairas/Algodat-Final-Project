package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Minimum Spanning Tree algorithms for undirected weighted graphs:
 * Kruskal's algorithm (with path-compressed union-by-rank Disjoint Set)
 * and Prim's algorithm (with min-heap {@link PriorityQueue}).
 */
public final class MST {
    private MST() {
    }

    private static void validateMSTGraph(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("MST requires an undirected graph.");
        }
        if (!graph.isWeighted()) {
            throw new IllegalArgumentException("MST requires a weighted graph.");
        }
    }

    /**
     * Internal Disjoint Set (Union-Find) with path compression and union by rank.
     */
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    /**
     * Kruskal's algorithm in O(E log E) time.
     * Produces a minimum spanning forest if the graph is disconnected.
     */
    public static List<Edge> kruskal(Graph graph) {
        validateMSTGraph(graph);
        int n = graph.getVertices();
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);

        DisjointSet ds = new DisjointSet(n);
        List<Edge> mst = new ArrayList<>();

        for (Edge edge : sortedEdges) {
            if (ds.union(edge.getSource(), edge.getDestination())) {
                mst.add(edge);
                if (mst.size() == n - 1) {
                    break;
                }
            }
        }
        return mst;
    }

    /**
     * Prim's algorithm starting from vertex 0 in O((V + E) log V) time.
     */
    public static List<Edge> prim(Graph graph) {
        return prim(graph, 0);
    }

    /**
     * Prim's algorithm starting from {@code startVertex}.
     * Iterates over remaining unvisited vertices if the graph is disconnected.
     */
    public static List<Edge> prim(Graph graph, int startVertex) {
        validateMSTGraph(graph);
        int n = graph.getVertices();
        if (startVertex < 0 || startVertex >= n) {
            throw new IndexOutOfBoundsException("Start vertex out of range: " + startVertex);
        }

        boolean[] inMST = new boolean[n];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        List<Edge> mst = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int seed = (startVertex + i) % n;
            if (inMST[seed]) {
                continue;
            }
            inMST[seed] = true;
            for (Edge edge : graph.getNeighbors(seed)) {
                if (!inMST[edge.getDestination()]) {
                    pq.offer(edge);
                }
            }
            while (!pq.isEmpty()) {
                Edge minEdge = pq.poll();
                int next = minEdge.getDestination();
                if (inMST[next]) {
                    continue;
                }
                inMST[next] = true;
                mst.add(minEdge);
                for (Edge neighbor : graph.getNeighbors(next)) {
                    if (!inMST[neighbor.getDestination()]) {
                        pq.offer(neighbor);
                    }
                }
            }
        }
        return mst;
    }

    public static double totalWeight(List<Edge> mstEdges) {
        double sum = 0.0;
        for (Edge edge : mstEdges) {
            sum += edge.getWeight();
        }
        return sum;
    }

    public static void printMST(String algorithmName, List<Edge> mstEdges) {
        System.out.println(algorithmName + " MST (" + mstEdges.size() + " edges):");
        for (Edge edge : mstEdges) {
            System.out.println("  " + edge.getSource() + " -- " + edge.getDestination()
                    + "  (w=" + Edge.formatWeight(edge.getWeight()) + ")");
        }
        System.out.println("  Total weight = " + Edge.formatWeight(totalWeight(mstEdges)));
    }
}
