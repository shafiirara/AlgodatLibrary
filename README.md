# AlgodatLibrary

Library Java sederhana untuk tugas akhir mata kuliah Algoritma dan Struktur Data. Semua struktur data dibuat sendiri, tanpa koleksi `java.util` dan tanpa library luar.

**Azzahra Shafira Rachman · F1D02510040 · A 2025**

## Isi

| Topik | Kelas | Yang bisa dilakukan |
| --- | --- | --- |
| [Linked list](src/rakit/list) | `SinglyLinkedList` | tambah, sisip, hapus, cari, balik |
| [Stack](src/rakit/stack) | `Stack`, `LinkedStack` | push, pop, peek |
| [Queue](src/rakit/queue) | `Queue`, `LinkedQueue` | enqueue, dequeue, peek |
| [Sorting](src/rakit/sort) | `Sorting` | bubble, selection, insertion, merge, quick |
| [Tree](src/rakit/tree) | `BinarySearchTree` | tambah, cari, hapus, empat traversal |
| [Graph](src/rakit/graph) | `Graph` | BFS, DFS, Dijkstra, Prim |

Klik nama topik untuk melihat penjelasan singkatnya. Daftar lengkap semua kelas dan method ada di [Dokumentasi API](API_DOCUMENTATION.md).

## Laporan

- [Laporan library](laporan/F1D02510040_LaporanLibrary.pdf)
- [Laporan MIMSE 2026](laporan/F1D02510040_LaporanMIMSE2026.pdf)

## Cara menjalankan

Butuh JDK 17 atau lebih baru.

Windows:

```bat
.\build.bat
java -jar out\algodat-library.jar
```

Linux atau macOS:

```bash
bash build.sh
java -jar out/algodat-library.jar
```

`build` melakukan kompilasi, menjalankan pengujian, lalu membuat JAR. JAR tersebut menjalankan demo semua topik.

## Contoh

```java
import rakit.stack.LinkedStack;
import rakit.stack.Stack;

public class Coba {
    public static void main(String[] args) {
        Stack<String> stack = new LinkedStack<>();
        stack.push("a");
        stack.push("b");
        System.out.println(stack.pop()); // b
    }
}
```

Simpan sebagai `Coba.java` di folder ini, lalu jalankan `java -cp out/algodat-library.jar Coba.java`.

## Pengujian

`TestAll` berisi 93 pemeriksaan: operasi normal, struktur kosong, indeks salah, data kembar, dan graph terputus. Hasil sorting dibandingkan dengan `Arrays.sort` dari Java.

| Topik | Pemeriksaan | Hasil |
| --- | ---: | --- |
| Linked list | 15 | Lulus |
| Stack | 6 | Lulus |
| Queue | 6 | Lulus |
| Sorting | 35 | Lulus |
| Tree | 15 | Lulus |
| Graph | 16 | Lulus |
| **Total** | **93** | **Lulus** |

## Susunan folder

```text
AlgodatLibrary/
├── src/rakit/
│   ├── list/      linked list
│   ├── stack/     stack
│   ├── queue/     queue
│   ├── sort/      sorting
│   ├── tree/      binary search tree
│   ├── graph/     graph
│   ├── demo/      contoh pemakaian
│   └── test/      pengujian
├── laporan/       laporan library dan MIMSE
├── API_DOCUMENTATION.md
├── build.bat      build untuk Windows
└── build.sh       build untuk Linux dan macOS
```