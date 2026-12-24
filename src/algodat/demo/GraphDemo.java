package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

/**
 * Demonstrates {@link Graph}, {@link CycleDetection}, {@link MST}, and {@link Dijkstra}.
 */
public final class GraphDemo {
    private GraphDemo() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  GRAPH ALGORITHMS DEMO");
        System.out.println("========================================");

        // 1. All 4 combinations + addEdge overload validation
        System.out.println("\n[1] Graph overload validation (weighted vs unweighted):");
        Graph dirUnweighted = new Graph(4, true, false);
        dirUnweighted.addEdge(0, 1);
        dirUnweighted.addEdge(1, 2);
        dirUnweighted.addEdge(2, 3);
        dirUnweighted.printGraph();

        Graph undirWeighted = new Graph(6, false, true);
        undirWeighted.addEdge(0, 1, 4);
        undirWeighted.addEdge(0, 2, 3);
        undirWeighted.addEdge(1, 2, 1);
        undirWeighted.addEdge(1, 3, 2);
        undirWeighted.addEdge(2, 3, 4);
        undirWeighted.addEdge(3, 4, 2);
        undirWeighted.addEdge(4, 5, 6);
        undirWeighted.printGraph();

        try {
            undirWeighted.addEdge(0, 5);
            throw new AssertionError("Expected IllegalStateException for unweighted addEdge on weighted graph");
        } catch (IllegalStateException e) {
            System.out.println("  Caught weighted guard  : " + e.getMessage());
        }
        try {
            dirUnweighted.addEdge(0, 3, 5);
            throw new AssertionError("Expected IllegalStateException for weighted addEdge on unweighted graph");
        } catch (IllegalStateException e) {
            System.out.println("  Caught unweighted guard: " + e.getMessage());
        }

        // 2. Cycle Detection (directed & undirected incl. self-loop & parallel edges)
        System.out.println("\n[2] Cycle Detection:");
        boolean dagCycle = CycleDetection.hasCycle(dirUnweighted);
        System.out.println("  Directed acyclic (0->1->2->3)     : " + dagCycle);
        require(!dagCycle, "DAG falsely flagged as cyclic");

        Graph dirCyclic = new Graph(3, true, false);
        dirCyclic.addEdge(0, 1);
        dirCyclic.addEdge(1, 2);
        dirCyclic.addEdge(2, 0);
        require(CycleDetection.hasCycle(dirCyclic), "Directed cycle missed");
        System.out.println("  Directed cyclic (0->1->2->0)      : true");

        Graph tree = new Graph(4, false, false);
        tree.addEdge(0, 1);
        tree.addEdge(1, 2);
        tree.addEdge(1, 3);
        require(!CycleDetection.hasCycle(tree), "Undirected tree falsely flagged");
        System.out.println("  Undirected tree                   : false");

        Graph selfLoop = new Graph(2, false, false);
        selfLoop.addEdge(0, 0);
        require(CycleDetection.hasCycle(selfLoop), "Self-loop cycle missed");
        System.out.println("  Undirected self-loop (0-0)        : true");

        Graph parallelEdge = new Graph(2, false, false);
        parallelEdge.addEdge(0, 1);
        parallelEdge.addEdge(0, 1);
        require(CycleDetection.hasCycle(parallelEdge), "Parallel-edge cycle missed");
        System.out.println("  Undirected parallel edge (0-1 x2) : true");

        // 3. MST: Kruskal == Prim total weight
        System.out.println("\n[3] Minimum Spanning Tree (Kruskal vs Prim):");
        List<Edge> kruskalMST = MST.kruskal(undirWeighted);
        List<Edge> primMST = MST.prim(undirWeighted);
        MST.printMST("Kruskal", kruskalMST);
        MST.printMST("Prim", primMST);
        double wK = MST.totalWeight(kruskalMST);
        double wP = MST.totalWeight(primMST);
        require(Math.abs(wK - wP) < 1e-9, "Kruskal (" + wK + ") != Prim (" + wP + ")");
        System.out.println("  Verified Kruskal == Prim weight: " + Edge.formatWeight(wK));

        // 4. Dijkstra Shortest Path
        System.out.println("\n[4] Dijkstra Shortest Paths:");
        Graph dirWeighted = new Graph(6, true, true);
        dirWeighted.addEdge(0, 1, 4);
        dirWeighted.addEdge(0, 2, 2);
        dirWeighted.addEdge(1, 2, 5);
        dirWeighted.addEdge(1, 3, 10);
        dirWeighted.addEdge(2, 4, 3);
        dirWeighted.addEdge(4, 3, 4);
        dirWeighted.addEdge(3, 1, 1);
        // Vertex 5 intentionally unreachable
        Dijkstra.Result res = Dijkstra.shortestPaths(dirWeighted, 0);
        res.printResults();
        require(res.getDistance(3) == 9.0 && res.getPath(3).equals(List.of(0, 2, 4, 3)),
                "Dijkstra shortest path to vertex 3 mismatch");
        require(!res.isReachable(5), "Vertex 5 should be unreachable");

        // Negative-weight guard
        Graph negGraph = new Graph(2, true, true);
        negGraph.addEdge(0, 1, -3);
        try {
            Dijkstra.shortestPaths(negGraph, 0);
            throw new AssertionError("Expected IllegalArgumentException for negative edge weight");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught negative-weight guard: " + e.getMessage());
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
