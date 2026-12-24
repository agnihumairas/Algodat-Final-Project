package algodat.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Single-source shortest path algorithm using a min-heap {@link PriorityQueue}.
 * Guards against negative edge weights, skips stale heap entries, and provides
 * both distance queries and path reconstruction.
 */
public final class Dijkstra {
    private Dijkstra() {
    }

    private record QueueEntry(int vertex, double distance) implements Comparable<QueueEntry> {
        @Override
        public int compareTo(QueueEntry other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    /**
     * Immutable shortest-path result containing distances, predecessors, and helpers.
     */
    public static final class Result {
        private final int source;
        private final double[] distances;
        private final int[] predecessors;

        Result(int source, double[] distances, int[] predecessors) {
            this.source = source;
            this.distances = distances;
            this.predecessors = predecessors;
        }

        public int getSource() {
            return source;
        }

        public double[] getDistances() {
            return Arrays.copyOf(distances, distances.length);
        }

        public int[] getPredecessors() {
            return Arrays.copyOf(predecessors, predecessors.length);
        }

        public double getDistance(int target) {
            return distances[target];
        }

        public boolean isReachable(int target) {
            return Double.isFinite(distances[target]);
        }

        public List<Integer> getPath(int target) {
            if (!isReachable(target)) {
                return List.of();
            }
            List<Integer> path = new ArrayList<>();
            for (int curr = target; curr != -1; curr = predecessors[curr]) {
                path.add(curr);
            }
            Collections.reverse(path);
            return path;
        }

        public void printResults() {
            System.out.println("Dijkstra shortest paths from source " + source + ":");
            for (int v = 0; v < distances.length; v++) {
                if (!isReachable(v)) {
                    System.out.println("  -> " + v + " : UNREACHABLE");
                } else {
                    System.out.println("  -> " + v + " : dist=" + Edge.formatWeight(distances[v])
                            + ", path=" + getPath(v));
                }
            }
        }
    }

    /**
     * Computes shortest paths from {@code source} to all reachable vertices.
     * Throws {@link IllegalArgumentException} if any edge in the graph has negative weight.
     */
    public static Result shortestPaths(Graph graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        int n = graph.getVertices();
        if (source < 0 || source >= n) {
            throw new IndexOutOfBoundsException("Source vertex out of range: " + source);
        }
        for (Edge edge : graph.getEdges()) {
            if (edge.getWeight() < 0) {
                throw new IllegalArgumentException(
                        "Dijkstra does not support negative edge weights: " + edge);
            }
        }

        double[] dist = new double[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(prev, -1);
        dist[source] = 0.0;

        PriorityQueue<QueueEntry> pq = new PriorityQueue<>();
        pq.offer(new QueueEntry(source, 0.0));

        while (!pq.isEmpty()) {
            QueueEntry current = pq.poll();
            // Skip stale entries that were superseded by a shorter path
            if (current.distance() > dist[current.vertex()]) {
                continue;
            }
            for (Edge edge : graph.getNeighbors(current.vertex())) {
                int next = edge.getDestination();
                double candidate = current.distance() + edge.getWeight();
                if (candidate < dist[next]) {
                    dist[next] = candidate;
                    prev[next] = current.vertex();
                    pq.offer(new QueueEntry(next, candidate));
                }
            }
        }

        return new Result(source, dist, prev);
    }
}
