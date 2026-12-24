package rakit.graph;

import java.util.Arrays;
import java.util.Comparator;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;
import rakit.queue.PriorityQueue;
import rakit.queue.Queue;

/**
 * Jalur terpendek dari satu simpul asal ke semua simpul lain dengan algoritma
 * Dijkstra. Dihitung sekali saat dibuat, lalu bisa ditanya berkali-kali.
 * Objek ini menggambarkan graf pada saat perhitungan dilakukan.
 */
public final class ShortestPath<V> {

    private record Candidate(int vertex, double distance) {
    }

    private final Graph<V> graph;
    private final double[] distance;
    private final int[] previous;

    /**
     * Menjalankan Dijkstra, O((V + E) log E).
     *
     * @throws IllegalArgumentException jika simpul asal tidak ada atau ada bobot negatif
     */
    public ShortestPath(Graph<V> graph, V source) {
        for (Graph.Arc arc : graph.arcs()) {
            if (arc.weight() < 0) {
                throw new IllegalArgumentException("Dijkstra tidak menerima bobot negatif");
            }
        }
        this.graph = graph;
        this.distance = new double[graph.vertexCount()];
        this.previous = new int[graph.vertexCount()];
        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        int start = graph.indexOf(source);
        distance[start] = 0;
        Queue<Candidate> nearest = new PriorityQueue<>(Comparator.comparingDouble(Candidate::distance));
        nearest.enqueue(new Candidate(start, 0));
        while (!nearest.isEmpty()) {
            Candidate current = nearest.dequeue();
            if (current.distance() > distance[current.vertex()]) {
                continue; // catatan lama, jalur yang lebih pendek sudah ditemukan
            }
            for (Graph.Arc arc : graph.outgoing(current.vertex())) {
                double candidate = current.distance() + arc.weight();
                if (candidate < distance[arc.to()]) {
                    distance[arc.to()] = candidate;
                    previous[arc.to()] = current.vertex();
                    nearest.enqueue(new Candidate(arc.to(), candidate));
                }
            }
        }
    }

    /** Jarak terpendek, atau Double.POSITIVE_INFINITY jika tidak terjangkau. */
    public double distanceTo(V target) {
        return distance[graph.indexOf(target)];
    }

    /** Mengembalikan true jika simpul tujuan bisa dicapai. */
    public boolean canReach(V target) {
        return distanceTo(target) < Double.POSITIVE_INFINITY;
    }

    /** Simpul dari asal sampai tujuan. Daftar kosong jika tidak terjangkau. */
    public LinearList<V> pathTo(V target) {
        LinearList<V> path = new SinglyLinkedList<>();
        if (canReach(target)) {
            for (int v = graph.indexOf(target); v != -1; v = previous[v]) {
                path.addFirst(graph.label(v));
            }
        }
        return path;
    }
}
