package algodat.graph;

/**
 * Cycle detection for both directed and undirected graphs.
 * <ul>
 *   <li><b>Directed</b>: 3-state DFS ({@code UNVISITED=0}, {@code VISITING=1}, {@code VISITED=2}).</li>
 *   <li><b>Undirected</b>: Parent-tracking DFS that explicitly handles self-loops
 *       and parallel edges (a second edge back to the immediate parent indicates a cycle).</li>
 * </ul>
 */
public final class CycleDetection {
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int VISITED = 2;

    private CycleDetection() {
    }

    public static boolean hasCycle(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        return graph.isDirected() ? hasCycleDirected(graph) : hasCycleUndirected(graph);
    }

    private static boolean hasCycleDirected(Graph graph) {
        int n = graph.getVertices();
        int[] state = new int[n];
        for (int v = 0; v < n; v++) {
            if (state[v] == UNVISITED && dfsDirected(graph, v, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsDirected(Graph graph, int v, int[] state) {
        state[v] = VISITING;
        for (Edge edge : graph.getNeighbors(v)) {
            int next = edge.getDestination();
            if (state[next] == VISITING) {
                return true;
            }
            if (state[next] == UNVISITED && dfsDirected(graph, next, state)) {
                return true;
            }
        }
        state[v] = VISITED;
        return false;
    }

    private static boolean hasCycleUndirected(Graph graph) {
        int n = graph.getVertices();
        boolean[] visited = new boolean[n];
        for (int v = 0; v < n; v++) {
            if (!visited[v] && dfsUndirected(graph, v, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsUndirected(Graph graph, int v, int parent, boolean[] visited) {
        visited[v] = true;
        boolean skippedParent = false;

        for (Edge edge : graph.getNeighbors(v)) {
            int next = edge.getDestination();
            // Self-loop is immediately a cycle
            if (next == v) {
                return true;
            }
            if (!visited[next]) {
                if (dfsUndirected(graph, next, v, visited)) {
                    return true;
                }
            } else if (next == parent) {
                // Skip exactly one edge back to parent; any second edge is a parallel-edge cycle
                if (skippedParent) {
                    return true;
                }
                skippedParent = true;
            } else {
                return true;
            }
        }
        return false;
    }
}
