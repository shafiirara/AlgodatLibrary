package rakit.graph;

import java.util.Comparator;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;
import rakit.queue.PriorityQueue;
import rakit.queue.Queue;
import rakit.sort.MergeSort;

/**
 * Minimum spanning tree: himpunan sisi termurah yang menghubungkan semua simpul.
 * Jika graf terputus, hasilnya hutan (satu pohon untuk tiap komponen).
 *
 * @param edges sisi yang terpilih
 * @param totalWeight jumlah bobot sisi yang terpilih
 * @param connected true jika semua simpul terhubung
 */
public record SpanningTree<V>(LinearList<Edge<V>> edges, double totalWeight, boolean connected) {

    private static final Comparator<Graph.Arc> BY_WEIGHT =
            Comparator.comparingDouble(Graph.Arc::weight);

    /**
     * Kruskal: ambil sisi dari yang paling ringan, lewati yang membentuk siklus.
     * O(E log E).
     *
     * @throws IllegalArgumentException jika graf berarah
     */
    public static <V> SpanningTree<V> kruskal(Graph<V> graph) {
        requireUndirected(graph);
        Graph.Arc[] sorted = new Graph.Arc[graph.edgeCount()];
        int next = 0;
        for (Graph.Arc arc : graph.arcs()) {
            sorted[next++] = arc;
        }
        new MergeSort().sort(sorted, BY_WEIGHT);

        DisjointSet groups = new DisjointSet(graph.vertexCount());
        LinearList<Graph.Arc> chosen = new SinglyLinkedList<>();
        for (Graph.Arc arc : sorted) {
            if (groups.union(arc.from(), arc.to())) {
                chosen.addLast(arc);
            }
        }
        return build(graph, chosen);
    }

    /**
     * Prim: mulai dari satu simpul, terus ambil sisi termurah yang keluar dari
     * pohon. Diulang untuk tiap komponen. O(E log E).
     *
     * @throws IllegalArgumentException jika graf berarah
     */
    public static <V> SpanningTree<V> prim(Graph<V> graph) {
        requireUndirected(graph);
        boolean[] inTree = new boolean[graph.vertexCount()];
        LinearList<Graph.Arc> chosen = new SinglyLinkedList<>();
        for (int start = 0; start < inTree.length; start++) {
            if (inTree[start]) {
                continue;
            }
            Queue<Graph.Arc> crossing = new PriorityQueue<>(BY_WEIGHT);
            join(graph, start, inTree, crossing);
            while (!crossing.isEmpty()) {
                Graph.Arc lightest = crossing.dequeue();
                if (!inTree[lightest.to()]) {
                    chosen.addLast(lightest);
                    join(graph, lightest.to(), inTree, crossing);
                }
            }
        }
        return build(graph, chosen);
    }

    private static <V> void join(Graph<V> graph, int vertex, boolean[] inTree,
                                 Queue<Graph.Arc> crossing) {
        inTree[vertex] = true;
        for (Graph.Arc arc : graph.outgoing(vertex)) {
            if (!inTree[arc.to()]) {
                crossing.enqueue(arc);
            }
        }
    }

    private static <V> SpanningTree<V> build(Graph<V> graph, LinearList<Graph.Arc> chosen) {
        LinearList<Edge<V>> edges = new SinglyLinkedList<>();
        double total = 0;
        for (Graph.Arc arc : chosen) {
            edges.addLast(graph.toEdge(arc));
            total += arc.weight();
        }
        return new SpanningTree<>(edges, total, chosen.size() >= graph.vertexCount() - 1);
    }

    private static void requireUndirected(Graph<?> graph) {
        if (graph.isDirected()) {
            throw new IllegalArgumentException("spanning tree butuh graf tidak berarah");
        }
    }
}
