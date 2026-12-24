package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Flexible Graph ADT supporting all 4 combinations:
 * (directed | undirected) x (weighted | unweighted).
 * Maintains both an adjacency list and a unique edge list, with strict
 * overload validation on {@code addEdge}.
 */
public class Graph {
    private final int vertices;
    private final boolean directed;
    private final boolean weighted;
    private final List<List<Edge>> adjacencyList;
    private final List<Edge> edges;

    public Graph(int vertices, boolean directed, boolean weighted) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Number of vertices must be positive, got: " + vertices);
        }
        this.vertices = vertices;
        this.directed = directed;
        this.weighted = weighted;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
        this.edges = new ArrayList<>();
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertices) {
            throw new IndexOutOfBoundsException("Vertex out of range [0, " + (vertices - 1) + "]: " + v);
        }
    }

    /**
     * Adds an unweighted edge (weight defaults to 1.0).
     * Throws {@link IllegalStateException} if this graph is configured as weighted.
     */
    public void addEdge(int src, int dest) {
        if (weighted) {
            throw new IllegalStateException(
                    "Graph is weighted; use addEdge(src, dest, weight) instead of addEdge(src, dest).");
        }
        insertEdge(src, dest, 1.0);
    }

    /**
     * Adds a weighted edge.
     * Throws {@link IllegalStateException} if this graph is configured as unweighted.
     */
    public void addEdge(int src, int dest, double weight) {
        if (!weighted) {
            throw new IllegalStateException(
                    "Graph is unweighted; use addEdge(src, dest) instead of addEdge(src, dest, weight).");
        }
        insertEdge(src, dest, weight);
    }

    private void insertEdge(int src, int dest, double weight) {
        validateVertex(src);
        validateVertex(dest);
        Edge edge = new Edge(src, dest, weight);
        edges.add(edge);
        adjacencyList.get(src).add(edge);
        if (!directed && src != dest) {
            adjacencyList.get(dest).add(new Edge(dest, src, weight));
        }
    }

    public int getVertices() {
        return vertices;
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean isWeighted() {
        return weighted;
    }

    public List<List<Edge>> getAdjacencyList() {
        return Collections.unmodifiableList(adjacencyList);
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(adjacencyList.get(vertex));
    }

    /**
     * Returns the list of unique edges (each undirected edge appears once).
     */
    public List<Edge> getEdges() {
        return Collections.unmodifiableList(edges);
    }

    public void printGraph() {
        String type = (directed ? "Directed" : "Undirected") + ", " + (weighted ? "Weighted" : "Unweighted");
        System.out.println("Graph (" + type + ", V=" + vertices + ", E=" + edges.size() + "):");
        for (int i = 0; i < vertices; i++) {
            StringBuilder sb = new StringBuilder("  ").append(i).append(" : ");
            List<Edge> neighbors = adjacencyList.get(i);
            for (int j = 0; j < neighbors.size(); j++) {
                Edge e = neighbors.get(j);
                sb.append(e.getDestination());
                if (weighted) {
                    sb.append("(w=").append(Edge.formatWeight(e.getWeight())).append(')');
                }
                if (j < neighbors.size() - 1) {
                    sb.append(", ");
                }
            }
            System.out.println(sb);
        }
    }
}
