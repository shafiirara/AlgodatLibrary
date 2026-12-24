# Dokumentasi API

[README](../README.md) · [Laporan teknis](LAPORAN.md) · **Dokumentasi API**

Isi: [list](#rakitlist) · [stack](#rakitstack) · [queue](#rakitqueue) · [heap](#rakitheap) · [sort](#rakitsort) · [tree](#rakittree) · [graph](#rakitgraph)

Aturan yang berlaku di semua package:

- `T` adalah tipe elemen dan `V` adalah tipe label simpul. Keduanya bebas, misalnya `Integer`, `String`, atau kelas buatan sendiri.
- Mengambil data dari struktur kosong melempar `NoSuchElementException`.
- Indeks di luar batas melempar `IndexOutOfBoundsException`.
- Argumen yang tidak masuk akal melempar `IllegalArgumentException`.
- Library tidak pernah mencetak ke layar. Semua hasil dikembalikan sebagai nilai.

Dokumentasi yang sama tersedia sebagai komentar Javadoc di kode. Versi HTML bisa dibuat dengan:

```bash
javadoc -encoding UTF-8 -d out/javadoc -sourcepath src -subpackages rakit
```

## rakit.list

`LinearList<T>` adalah ADT daftar berurutan. Tiga kelas mengimplementasikannya, dan semuanya bisa dipakai di `for-each`. Pada tabel berikut, n adalah jumlah elemen.

| Method | Kegunaan | Singly | Doubly | Circular |
| --- | --- | --- | --- | --- |
| `void addFirst(T value)` | Tambah di depan | O(1) | O(1) | O(1) |
| `void addLast(T value)` | Tambah di belakang | O(1) | O(1) | O(1) |
| `void insert(int index, T value)` | Sisipkan di posisi tertentu | O(n) | O(n) | O(n) |
| `T get(int index)` | Ambil tanpa menghapus | O(n) | O(n) | O(n) |
| `T set(int index, T value)` | Ganti, kembalikan nilai lama | O(n) | O(n) | O(n) |
| `T removeFirst()` | Hapus elemen depan | O(1) | O(1) | O(1) |
| `T removeLast()` | Hapus elemen belakang | O(n) | O(1) | O(n) |
| `T removeAt(int index)` | Hapus di posisi tertentu | O(n) | O(n) | O(n) |
| `int indexOf(T value)` | Posisi pertama, atau -1 | O(n) | O(n) | O(n) |
| `boolean contains(T value)` | Apakah nilai ada | O(n) | O(n) | O(n) |
| `int size()`, `boolean isEmpty()` | Ukuran | O(1) | O(1) | O(1) |
| `void clear()` | Kosongkan | O(1) | O(1) | O(1) |

Method khusus:

| Kelas | Method | Kegunaan | Waktu |
| --- | --- | --- | --- |
| `SinglyLinkedList` | `void reverse()` | Balik urutan tanpa node baru | O(n) |
| `DoublyLinkedList` | `Iterable<T> backward()` | Baca dari belakang ke depan | O(n) |
| `CircularLinkedList` | `void rotate()` | Elemen pertama pindah ke belakang | O(1) |

```java
LinearList<String> tugas = new SinglyLinkedList<>();
tugas.addLast("kuis");
tugas.addLast("laporan");
tugas.insert(1, "praktikum");
System.out.println(tugas); // [kuis, praktikum, laporan]
```

## rakit.stack

`Stack<T>` adalah ADT tumpukan (LIFO). Implementasinya `LinkedStack` (di atas linked list) dan `ArrayStack` (di atas array yang membesar sendiri).

| Method | Kegunaan | LinkedStack | ArrayStack |
| --- | --- | --- | --- |
| `void push(T value)` | Taruh di puncak | O(1) | O(1) rata-rata |
| `T pop()` | Ambil dan hapus puncak | O(1) | O(1) |
| `T peek()` | Lihat puncak | O(1) | O(1) |
| `int size()`, `boolean isEmpty()` | Ukuran | O(1) | O(1) |

`Expression` adalah penerapan stack untuk ekspresi matematika. n adalah panjang teks.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `static LinearList<String> toPostfix(String infix)` | Ubah infix menjadi token postfix | O(n) |
| `static double evaluate(String infix)` | Hitung nilai ekspresi | O(n) |

Mendukung `+ - * / ^`, desimal, dan kurung. Ekspresi yang salah susun melempar `IllegalArgumentException`; pembagian dengan nol melempar `ArithmeticException`. Minus di depan angka belum didukung, jadi tulis `(0 - 5)`.

```java
System.out.println(Expression.toPostfix("(3 + 4) * 2")); // [3, 4, +, 2, *]
System.out.println(Expression.evaluate("(3 + 4) * 2"));  // 14.0
```

## rakit.queue

`Queue<T>` adalah ADT antrean. `LinkedQueue` dan `ArrayQueue` bersifat FIFO. `PriorityQueue` mengeluarkan elemen terkecil menurut `Comparator` lebih dulu; urutan antar elemen berprioritas sama tidak dijamin, dan `null` ditolak dengan `NullPointerException`.

| Method | Kegunaan | LinkedQueue | ArrayQueue | PriorityQueue |
| --- | --- | --- | --- | --- |
| `void enqueue(T value)` | Masuk antrean | O(1) | O(1) rata-rata | O(log n) |
| `T dequeue()` | Keluar sesuai giliran | O(1) | O(1) | O(log n) |
| `T peek()` | Lihat giliran berikutnya | O(1) | O(1) | O(1) |
| `int size()`, `boolean isEmpty()` | Ukuran | O(1) | O(1) | O(1) |

Constructor: `new LinkedQueue<>()`, `new ArrayQueue<>()`, `new ArrayQueue<>(int initialCapacity)`, `new PriorityQueue<>(Comparator order)`.

```java
Queue<Integer> antrean = new PriorityQueue<>(Comparator.naturalOrder());
antrean.enqueue(30);
antrean.enqueue(10);
System.out.println(antrean.dequeue()); // 10
```

## rakit.heap

`BinaryHeap<T>` adalah pohon biner lengkap di dalam array. `Comparator.naturalOrder()` menghasilkan min-heap, `Comparator.reverseOrder()` menghasilkan max-heap.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `BinaryHeap(Comparator order)` | Heap kosong | O(1) |
| `BinaryHeap(T[] source, Comparator order)` | Bangun dari array, array asal tidak berubah | O(n) |
| `void insert(T value)` | Tambah elemen, `null` ditolak | O(log n) |
| `T top()` | Lihat akar | O(1) |
| `T extractTop()` | Ambil akar | O(log n) |
| `int size()`, `boolean isEmpty()` | Ukuran | O(1) |

```java
BinaryHeap<Integer> terbesar = new BinaryHeap<>(Comparator.reverseOrder());
terbesar.insert(4);
terbesar.insert(9);
System.out.println(terbesar.top()); // 9
```

## rakit.sort

Semua algoritma mengimplementasikan `Sorter`, sehingga bisa saling ditukar.

| Method | Kegunaan |
| --- | --- |
| `void sort(T[] data)` | Urutkan menaik |
| `void sort(T[] data, Comparator order)` | Urutkan menurut aturan sendiri |
| `static boolean isSorted(T[] data, Comparator order)` | Periksa apakah sudah terurut |

| Kelas | Terbaik | Rata-rata | Terburuk | Memori tambahan | Stabil |
| --- | --- | --- | --- | --- | --- |
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | Tidak |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(n) | Ya |
| `QuickSort` | O(n) jika semua nilai sama | O(n log n) | O(n²) | O(log n) | Tidak |
| `HeapSort` | O(n) jika semua nilai sama | O(n log n) | O(n log n) | O(n) | Tidak |

Stabil artinya elemen yang nilainya sama tetap dalam urutan semula. Array harus bertipe objek (`Integer[]`, bukan `int[]`).

```java
Integer[] angka = {42, 7, 19};
new MergeSort().sort(angka);
System.out.println(Arrays.toString(angka)); // [7, 19, 42]
```

## rakit.tree

`BinarySearchTree<T>` menyimpan nilai unik. h adalah tinggi pohon: sekitar log n untuk data acak, n untuk data yang dimasukkan terurut.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `BinarySearchTree(Comparator order)` | Pohon kosong | O(1) |
| `boolean insert(T value)` | Tambah; false jika sudah ada | O(h) |
| `boolean contains(T value)` | Cari | O(h) |
| `boolean remove(T value)` | Hapus; false jika tidak ada | O(h) |
| `T min()`, `T max()` | Nilai terkecil dan terbesar | O(h) |
| `LinearList<T> inOrder()` | Kiri, node, kanan (terurut) | O(n) |
| `LinearList<T> preOrder()` | Node, kiri, kanan | O(n) |
| `LinearList<T> postOrder()` | Kiri, kanan, node | O(n) |
| `LinearList<T> levelOrder()` | Tingkat demi tingkat | O(n) |
| `int height()` | Banyak tingkat | O(n) |
| `int size()`, `boolean isEmpty()` | Ukuran | O(1) |

```java
BinarySearchTree<Integer> pohon = new BinarySearchTree<>(Comparator.naturalOrder());
pohon.insert(50);
pohon.insert(30);
pohon.insert(70);
System.out.println(pohon.inOrder());  // [30, 50, 70]
System.out.println(pohon.preOrder()); // [50, 30, 70]
```

## rakit.graph

Pada kolom waktu, V adalah jumlah simpul dan E adalah jumlah sisi.

`Graph<V>` memakai adjacency list, bisa berarah atau tidak berarah.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `static Graph<V> directed()` | Graf berarah kosong | O(1) |
| `static Graph<V> undirected()` | Graf tidak berarah kosong | O(1) |
| `boolean addVertex(V label)` | Tambah simpul; false jika sudah ada | O(V) |
| `void addEdge(V from, V to)` | Tambah sisi berbobot 1 | O(V) |
| `void addEdge(V from, V to, double weight)` | Tambah sisi berbobot; simpul baru dibuat otomatis | O(V) |
| `boolean containsVertex(V label)` | Apakah simpul ada | O(V) |
| `LinearList<V> vertices()` | Semua simpul | O(V) |
| `LinearList<Edge<V>> edges()` | Semua sisi | O(E) |
| `LinearList<Edge<V>> edgesFrom(V label)` | Sisi yang keluar dari simpul | O(V + derajat) |
| `boolean isDirected()`, `int vertexCount()`, `int edgeCount()` | Informasi graf | O(1) |

`Edge<V>` adalah record dengan `from()`, `to()`, dan `weight()`.

`Traversal`:

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `static LinearList<V> bfs(Graph<V> graph, V start)` | Telusur melebar | O(V + E) |
| `static LinearList<V> dfs(Graph<V> graph, V start)` | Telusur mendalam | O(V + E) |
| `static LinearList<V> topologicalOrder(Graph<V> graph)` | Urutan prasyarat (graf berarah tanpa siklus) | O(V + E) |
| `static boolean hasCycle(Graph<V> graph)` | Deteksi siklus, kedua jenis graf | O(V + E)¹ |

¹ Untuk graf tidak berarah ada faktor tambahan dari union-find yang nilainya hampir konstan.

`ShortestPath<V>` (Dijkstra, bobot tidak boleh negatif):

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `ShortestPath(Graph<V> graph, V source)` | Hitung jarak dari satu asal | O((V + E) log E) |
| `double distanceTo(V target)` | Jarak, atau tak hingga | O(V) |
| `boolean canReach(V target)` | Apakah terjangkau | O(V) |
| `LinearList<V> pathTo(V target)` | Simpul yang dilewati | O(V) |

`SpanningTree<V>` (graf tidak berarah):

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `static SpanningTree<V> kruskal(Graph<V> graph)` | MST dengan mengurutkan sisi | O(V + E log E) |
| `static SpanningTree<V> prim(Graph<V> graph)` | MST dengan antrean prioritas | O(V + E log E) |
| `LinearList<Edge<V>> edges()` | Sisi terpilih | O(1) |
| `double totalWeight()` | Jumlah bobot | O(1) |
| `boolean connected()` | false jika graf terputus | O(1) |

`DisjointSet` (union-find untuk nomor 0 sampai count - 1): `DisjointSet(int count)`, `int find(int item)`, `boolean union(int a, int b)` yang bernilai false jika sudah sekelompok, dan `int groups()`.

```java
Graph<String> kampus = Graph.undirected();
kampus.addEdge("Gerbang", "Kantin", 2);
kampus.addEdge("Kantin", "Lab", 8);
System.out.println(Traversal.bfs(kampus, "Gerbang"));           // [Gerbang, Kantin, Lab]
System.out.println(SpanningTree.kruskal(kampus).totalWeight()); // 10.0
```
