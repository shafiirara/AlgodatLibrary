package rakit.graph;

import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;
import rakit.queue.LinkedQueue;
import rakit.queue.Queue;
import rakit.stack.LinkedStack;
import rakit.stack.Stack;

/** Penelusuran graf: BFS, DFS, urutan topologis, dan deteksi siklus. */
public final class Traversal {

    private Traversal() {
    }

    /** Breadth-first search: simpul terdekat (jumlah sisi) dikunjungi dulu, O(V + E). */
    public static <V> LinearList<V> bfs(Graph<V> graph, V start) {
        LinearList<V> visitOrder = new SinglyLinkedList<>();
        boolean[] seen = new boolean[graph.vertexCount()];
        Queue<Integer> waiting = new LinkedQueue<>();
        int first = graph.indexOf(start);
        seen[first] = true;
        waiting.enqueue(first);
        while (!waiting.isEmpty()) {
            int current = waiting.dequeue();
            visitOrder.addLast(graph.label(current));
            for (Graph.Arc arc : graph.outgoing(current)) {
                if (!seen[arc.to()]) {
                    seen[arc.to()] = true;
                    waiting.enqueue(arc.to());
                }
            }
        }
        return visitOrder;
    }

    /** Depth-first search dengan stack sendiri (bukan rekursi), O(V + E). */
    public static <V> LinearList<V> dfs(Graph<V> graph, V start) {
        LinearList<V> visitOrder = new SinglyLinkedList<>();
        boolean[] visited = new boolean[graph.vertexCount()];
        Stack<Integer> pending = new LinkedStack<>();
        pending.push(graph.indexOf(start));
        while (!pending.isEmpty()) {
            int current = pending.pop();
            if (visited[current]) {
                continue;
            }
            visited[current] = true;
            visitOrder.addLast(graph.label(current));
            // Dibalik dulu supaya tetangga pertama berada di puncak stack.
            LinearList<Integer> reversed = new SinglyLinkedList<>();
            for (Graph.Arc arc : graph.outgoing(current)) {
                reversed.addFirst(arc.to());
            }
            for (int neighbor : reversed) {
                pending.push(neighbor);
            }
        }
        return visitOrder;
    }

    /**
     * Urutan topologis dengan algoritma Kahn, O(V + E).
     *
     * @throws IllegalArgumentException jika graf tidak berarah atau punya siklus
     */
    public static <V> LinearList<V> topologicalOrder(Graph<V> graph) {
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("urutan topologis butuh graf berarah");
        }
        LinearList<V> order = kahn(graph);
        if (order.size() < graph.vertexCount()) {
            throw new IllegalArgumentException("graf mempunyai siklus");
        }
        return order;
    }

    /**
     * Memeriksa adanya siklus, termasuk self-loop dan sisi ganda.
     *
     * <p>Berarah: ada siklus jika algoritma Kahn tidak bisa menghabiskan semua
     * simpul. Tidak berarah: ada siklus jika sebuah sisi menghubungkan dua simpul
     * yang sudah berada di kelompok yang sama.
     */
    public static <V> boolean hasCycle(Graph<V> graph) {
        if (graph.isDirected()) {
            return kahn(graph).size() < graph.vertexCount();
        }
        DisjointSet groups = new DisjointSet(graph.vertexCount());
        for (Graph.Arc arc : graph.arcs()) {
            if (!groups.union(arc.from(), arc.to())) {
                return true;
            }
        }
        return false;
    }

    private static <V> LinearList<V> kahn(Graph<V> graph) {
        int[] incoming = new int[graph.vertexCount()];
        for (Graph.Arc arc : graph.arcs()) {
            incoming[arc.to()]++;
        }
        Queue<Integer> ready = new LinkedQueue<>();
        for (int i = 0; i < incoming.length; i++) {
            if (incoming[i] == 0) {
                ready.enqueue(i);
            }
        }
        LinearList<V> order = new SinglyLinkedList<>();
        while (!ready.isEmpty()) {
            int current = ready.dequeue();
            order.addLast(graph.label(current));
            for (Graph.Arc arc : graph.outgoing(current)) {
                if (--incoming[arc.to()] == 0) {
                    ready.enqueue(arc.to());
                }
            }
        }
        return order;
    }
}
