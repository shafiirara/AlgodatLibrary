package rakit.graph;

/**
 * Union-find: mencatat simpul mana saja yang sudah berada dalam satu kelompok.
 * Memakai union by size dan path compression, sehingga tiap operasi hampir O(1).
 */
public final class DisjointSet {

    private final int[] parent;
    private final int[] size;
    private int groups;

    /** Membuat {@code count} kelompok yang masing-masing berisi satu anggota. */
    public DisjointSet(int count) {
        parent = new int[count];
        size = new int[count];
        groups = count;
        for (int i = 0; i < count; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    /** Wakil kelompok tempat {@code item} berada. */
    public int find(int item) {
        while (parent[item] != item) {
            parent[item] = parent[parent[item]]; // pendekkan jalur sambil berjalan
            item = parent[item];
        }
        return item;
    }

    /** Menggabungkan dua kelompok. Mengembalikan false jika sudah satu kelompok. */
    public boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        if (size[rootA] < size[rootB]) {
            int temporary = rootA;
            rootA = rootB;
            rootB = temporary;
        }
        parent[rootB] = rootA;
        size[rootA] += size[rootB];
        groups--;
        return true;
    }

    /** Banyaknya kelompok yang tersisa. */
    public int groups() {
        return groups;
    }
}
