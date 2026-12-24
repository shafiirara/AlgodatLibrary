package rakit.graph;

import rakit.list.SinglyLinkedList;
import rakit.queue.LinkedQueue;
import rakit.queue.Queue;

public class Graph {

    private static final int INFINITY = Integer.MAX_VALUE;

    private final String[] names;
    private final int[][] weights;

    /** Membuat graph dengan simpul-simpul yang disebutkan, belum ada sisi. */
    public Graph(String... names) {
        this.names = names.clone();
        this.weights = new int[names.length][names.length];
    }

    /** Menghubungkan dua simpul. Bobot harus lebih dari 0. */
    public void connect(String a, String b, int weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("bobot harus lebih dari 0");
        }
        int from = indexOf(a);
        int to = indexOf(b);
        if (from == to) {
            throw new IllegalArgumentException("simpul tidak bisa terhubung ke dirinya sendiri");
        }
        weights[from][to] = weight;
        weights[to][from] = weight;
    }

    /** Menelusuri melebar dengan queue: yang terdekat dikunjungi dulu. */
    public SinglyLinkedList<String> bfs(String start) {
        SinglyLinkedList<String> result = new SinglyLinkedList<>();
        boolean[] visited = new boolean[names.length];
        Queue<Integer> waiting = new LinkedQueue<>();
        waiting.enqueue(indexOf(start));
        visited[indexOf(start)] = true;
        while (!waiting.isEmpty()) {
            int current = waiting.dequeue();
            result.addLast(names[current]);
            for (int next = 0; next < names.length; next++) {
                if (weights[current][next] > 0 && !visited[next]) {
                    visited[next] = true;
                    waiting.enqueue(next);
                }
            }
        }
        return result;
    }

    /** Menelusuri mendalam dengan rekursi: satu jalur diikuti sampai habis dulu. */
    public SinglyLinkedList<String> dfs(String start) {
        SinglyLinkedList<String> result = new SinglyLinkedList<>();
        dfs(indexOf(start), new boolean[names.length], result);
        return result;
    }

    private void dfs(int current, boolean[] visited, SinglyLinkedList<String> result) {
        visited[current] = true;
        result.addLast(names[current]);
        for (int next = 0; next < names.length; next++) {
            if (weights[current][next] > 0 && !visited[next]) {
                dfs(next, visited, result);
            }
        }
    }

    /** Jalur terpendek dengan Dijkstra. List kosong jika tujuan tidak terjangkau. */
    public SinglyLinkedList<String> shortestPath(String start, String end) {
        int[] distance = new int[names.length];
        int[] previous = new int[names.length];
        boolean[] done = new boolean[names.length];
        for (int i = 0; i < names.length; i++) {
            distance[i] = INFINITY;
            previous[i] = -1;
        }
        distance[indexOf(start)] = 0;

        int current = nearest(distance, done);
        while (current != -1) {
            done[current] = true;
            for (int next = 0; next < names.length; next++) {
                int weight = weights[current][next];
                if (weight > 0 && distance[current] + weight < distance[next]) {
                    distance[next] = distance[current] + weight;
                    previous[next] = current;
                }
            }
            current = nearest(distance, done);
        }

        SinglyLinkedList<String> path = new SinglyLinkedList<>();
        if (distance[indexOf(end)] != INFINITY) {
            for (int i = indexOf(end); i != -1; i = previous[i]) {
                path.addFirst(names[i]);
            }
        }
        return path;
    }

    /** Menjumlahkan bobot sisi di sepanjang jalur, misalnya hasil shortestPath. */
    public int pathLength(SinglyLinkedList<String> path) {
        int total = 0;
        String previous = null;
        for (String name : path) {
            if (previous != null) {
                int weight = weights[indexOf(previous)][indexOf(name)];
                if (weight == 0) {
                    throw new IllegalArgumentException(previous + " dan " + name + " tidak terhubung");
                }
                total += weight;
            }
            previous = name;
        }
        return total;
    }

    /**
     * Minimum spanning tree dengan algoritma Prim, dimulai dari simpul pertama.
     * Hasilnya graph baru yang hanya berisi sisi terpilih.
     */
    public Graph minimumSpanningTree() {
        Graph tree = new Graph(names);
        int[] cheapest = new int[names.length];
        int[] connector = new int[names.length];
        boolean[] done = new boolean[names.length];
        for (int i = 0; i < names.length; i++) {
            cheapest[i] = i == 0 ? 0 : INFINITY;
        }
        for (int count = 0; count < names.length; count++) {
            int current = nearest(cheapest, done);
            if (current == -1) {
                throw new IllegalStateException("graph terputus");
            }
            done[current] = true;
            if (current != 0) {
                tree.connect(names[current], names[connector[current]], cheapest[current]);
            }
            for (int next = 0; next < names.length; next++) {
                int weight = weights[current][next];
                if (weight > 0 && !done[next] && weight < cheapest[next]) {
                    cheapest[next] = weight;
                    connector[next] = current;
                }
            }
        }
        return tree;
    }

    /** Jumlah bobot semua sisi. */
    public int totalWeight() {
        int total = 0;
        for (int a = 0; a < names.length; a++) {
            for (int b = a + 1; b < names.length; b++) {
                total += weights[a][b];
            }
        }
        return total;
    }

    /** Daftar sisi, misalnya "A-B(3) B-C(1)". */
    @Override
    public String toString() {
        String text = "";
        for (int a = 0; a < names.length; a++) {
            for (int b = a + 1; b < names.length; b++) {
                if (weights[a][b] > 0) {
                    text += names[a] + "-" + names[b] + "(" + weights[a][b] + ") ";
                }
            }
        }
        return text.trim();
    }

    /** Simpul bernilai terkecil yang belum selesai, atau -1 jika tidak ada. */
    private int nearest(int[] values, boolean[] done) {
        int best = -1;
        for (int i = 0; i < values.length; i++) {
            if (!done[i] && values[i] != INFINITY && (best == -1 || values[i] < values[best])) {
                best = i;
            }
        }
        return best;
    }

    private int indexOf(String name) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(name)) {
                return i;
            }
        }
        throw new IllegalArgumentException("simpul tidak ada: " + name);
    }
}
