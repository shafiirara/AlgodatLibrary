package rakit.graph;

import java.util.Arrays;
import java.util.Objects;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;

/**
 * Graf berbobot dengan adjacency list, bisa berarah atau tidak berarah.
 *
 * <p>Pemakai library bekerja dengan label simpul (misalnya nama kota). Di dalam,
 * setiap label diberi nomor 0, 1, 2, ... supaya algoritma bisa memakai array.
 *
 * @param <V> tipe label simpul
 */
public final class Graph<V> {

    /** Sisi versi internal yang memakai nomor simpul. */
    record Arc(int from, int to, double weight) {
    }

    private static final class Vertex {
        final Object label;
        final LinearList<Arc> outgoing = new SinglyLinkedList<>();

        Vertex(Object label) {
            this.label = label;
        }
    }

    private final boolean directed;
    private final LinearList<Arc> arcs = new SinglyLinkedList<>();
    private Vertex[] vertices = new Vertex[8];
    private int vertexCount;

    private Graph(boolean directed) {
        this.directed = directed;
    }

    /** Membuat graf berarah kosong. */
    public static <V> Graph<V> directed() {
        return new Graph<>(true);
    }

    /** Membuat graf tidak berarah kosong. */
    public static <V> Graph<V> undirected() {
        return new Graph<>(false);
    }

    /** Menambah simpul. Mengembalikan false jika label sudah ada. */
    public boolean addVertex(V label) {
        Objects.requireNonNull(label, "label tidak boleh null");
        if (find(label) >= 0) {
            return false;
        }
        if (vertexCount == vertices.length) {
            vertices = Arrays.copyOf(vertices, vertexCount * 2);
        }
        vertices[vertexCount++] = new Vertex(label);
        return true;
    }

    /** Menambah sisi berbobot 1. */
    public void addEdge(V from, V to) {
        addEdge(from, to, 1);
    }

    /**
     * Menambah sisi. Simpul yang belum ada dibuat otomatis.
     *
     * @throws IllegalArgumentException jika bobot NaN atau tak hingga
     */
    public void addEdge(V from, V to, double weight) {
        if (Double.isNaN(weight) || Double.isInfinite(weight)) {
            throw new IllegalArgumentException("bobot harus berupa angka berhingga");
        }
        addVertex(from);
        addVertex(to);
        Arc arc = new Arc(find(from), find(to), weight);
        arcs.addLast(arc);
        vertices[arc.from()].outgoing.addLast(arc);
        if (!directed && arc.from() != arc.to()) {
            vertices[arc.to()].outgoing.addLast(new Arc(arc.to(), arc.from(), weight));
        }
    }

    /** Mengembalikan true jika simpul ada. */
    public boolean containsVertex(V label) {
        return find(label) >= 0;
    }

    /** Daftar simpul sesuai urutan ditambahkan. */
    public LinearList<V> vertices() {
        LinearList<V> result = new SinglyLinkedList<>();
        for (int i = 0; i < vertexCount; i++) {
            result.addLast(label(i));
        }
        return result;
    }

    /**
     * Sisi yang keluar dari sebuah simpul.
     *
     * @throws IllegalArgumentException jika simpul tidak ada
     */
    public LinearList<Edge<V>> edgesFrom(V label) {
        return toEdges(outgoing(indexOf(label)));
    }

    /** Semua sisi. Sisi tidak berarah hanya muncul satu kali. */
    public LinearList<Edge<V>> edges() {
        return toEdges(arcs);
    }

    /** Mengembalikan true jika graf berarah. */
    public boolean isDirected() {
        return directed;
    }

    /** Banyaknya simpul. */
    public int vertexCount() {
        return vertexCount;
    }

    /** Banyaknya sisi. */
    public int edgeCount() {
        return arcs.size();
    }

    // ---- Akses internal untuk algoritma di package ini ----

    int indexOf(V label) {
        int index = find(label);
        if (index < 0) {
            throw new IllegalArgumentException("simpul tidak ada: " + label);
        }
        return index;
    }

    @SuppressWarnings("unchecked") // label hanya diisi lewat addVertex(V)
    V label(int index) {
        return (V) vertices[index].label;
    }

    LinearList<Arc> outgoing(int index) {
        return vertices[index].outgoing;
    }

    LinearList<Arc> arcs() {
        return arcs;
    }

    Edge<V> toEdge(Arc arc) {
        return new Edge<>(label(arc.from()), label(arc.to()), arc.weight());
    }

    private LinearList<Edge<V>> toEdges(LinearList<Arc> source) {
        LinearList<Edge<V>> result = new SinglyLinkedList<>();
        for (Arc arc : source) {
            result.addLast(toEdge(arc));
        }
        return result;
    }

    private int find(Object label) {
        for (int i = 0; i < vertexCount; i++) {
            if (vertices[i].label.equals(label)) {
                return i;
            }
        }
        return -1;
    }
}
