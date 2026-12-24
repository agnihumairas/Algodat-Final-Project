package algodat.graph;

import java.util.Objects;

/**
 * Graph edge connecting {@code source} to {@code destination} with an optional
 * {@code weight}. Implements {@link Comparable} ordered by ascending weight.
 */
public class Edge implements Comparable<Edge> {
    private final int source;
    private final int destination;
    private final double weight;

    public Edge(int source, int destination) {
        this(source, destination, 1.0);
    }

    public Edge(int source, int destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Double.compare(this.weight, other.weight);
    }

    public static String formatWeight(double w) {
        if (w == Math.rint(w) && Double.isFinite(w)) {
            return String.valueOf((long) w);
        }
        return String.valueOf(w);
    }

    @Override
    public String toString() {
        return "(" + source + " -> " + destination + ", w=" + formatWeight(weight) + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Edge other)) {
            return false;
        }
        return source == other.source
                && destination == other.destination
                && Double.compare(weight, other.weight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, destination, weight);
    }
}
