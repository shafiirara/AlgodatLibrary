package rakit.graph;

/**
 * Sisi graf dari {@code from} ke {@code to} dengan bobot {@code weight}.
 *
 * @param <V> tipe label simpul
 */
public record Edge<V>(V from, V to, double weight) {

    @Override
    public String toString() {
        return from + "-" + to + "(" + weight + ")";
    }
}
