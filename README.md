# RakitDS

Library Java untuk struktur data dan algoritma dasar. Seluruh struktur dirakit dari nol: tidak memakai koleksi `java.util` seperti `ArrayList` atau `HashMap`, dan tidak butuh library luar.

Proyek akhir mata kuliah Algoritma dan Struktur Data.
**[AZZAHRA SHAFIRA RACHMAN] · [F1D02510040] · [A 2025]**

| Dokumen | Isi |
| --- | --- |
| [Laporan teknis](docs/LAPORAN.md) | Rancangan, kompleksitas, pengujian, dan evaluasi |
| [Dokumentasi API](docs/API.md) | Semua kelas dan method publik beserta contohnya |

## Isi library

| Package | Kelas | Topik |
| --- | --- | --- |
| `rakit.list` | `LinearList`, `SinglyLinkedList`, `DoublyLinkedList`, `CircularLinkedList` | Linked list |
| `rakit.stack` | `Stack`, `LinkedStack`, `ArrayStack`, `Expression` | Stack, infix ke postfix |
| `rakit.queue` | `Queue`, `LinkedQueue`, `ArrayQueue`, `PriorityQueue` | Queue |
| `rakit.heap` | `BinaryHeap` | Min-heap dan max-heap |
| `rakit.sort` | `Sorter`, `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `HeapSort` | Sorting |
| `rakit.tree` | `BinarySearchTree` | Tree dan traversal |
| `rakit.graph` | `Graph`, `Edge`, `Traversal`, `ShortestPath`, `SpanningTree`, `DisjointSet` | BFS, DFS, siklus, Dijkstra, Kruskal, Prim |

## Menjalankan

Butuh JDK 17 atau lebih baru (cek dengan `javac -version`).

Windows (PowerShell atau CMD):

```bat
.\build.bat
java -jar out\rakit-ds-1.0.0.jar
```

Linux, macOS, atau Git Bash:

```bash
bash build.sh
java -jar out/rakit-ds-1.0.0.jar
```

Skrip build melakukan kompilasi, menjalankan semua pengujian, lalu membuat JAR. Jika ada pengujian yang gagal, JAR tidak dibuat.

Demo satu topik saja (`list`, `stack`, `queue`, `sort`, `tree`, atau `graph`):

```bash
java -jar out/rakit-ds-1.0.0.jar graph
```

Mengulang pengukuran yang ada di laporan (di Windows, ganti `:` dengan `;` dan pakai tanda kutip: `"out/main;out/test"`):

```bash
java -cp out/main:out/test rakit.bench.Benchmark
```

## Memakai di proyek lain

Simpan kode ini sebagai `Coba.java` di folder yang sama dengan file JAR:

```java
import rakit.graph.Graph;
import rakit.graph.ShortestPath;

public class Coba {
    public static void main(String[] args) {
        Graph<String> peta = Graph.undirected();
        peta.addEdge("Rumah", "Pasar", 4);
        peta.addEdge("Rumah", "Masjid", 1);
        peta.addEdge("Masjid", "Pasar", 2);

        ShortestPath<String> rute = new ShortestPath<>(peta, "Rumah");
        System.out.println(rute.pathTo("Pasar"));     // [Rumah, Masjid, Pasar]
        System.out.println(rute.distanceTo("Pasar")); // 3.0
    }
}
```

```bash
java -cp rakit-ds-1.0.0.jar Coba.java
```

## Susunan folder

```text
rakit-ds/
├── src/rakit/      kode library (7 package)
├── demo/rakit/     contoh pemakaian
├── test/rakit/     pengujian otomatis
├── bench/rakit/    pengukuran untuk laporan
├── docs/           laporan dan dokumentasi API
├── build.sh        build untuk Linux, macOS, Git Bash
└── build.bat       build untuk Windows
```
