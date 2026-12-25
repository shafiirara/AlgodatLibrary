# Dokumentasi API

[README](README.md)

Dokumen ini berisi semua kelas dan method yang bisa dipakai dari AlgodatLibrary. Pada kolom kompleksitas, n adalah banyak data.

## Struktur package

| Package | Kelas | Isi |
| --- | --- | --- |
| `rakit.list` | `SinglyLinkedList` | Linked list satu arah |
| `rakit.stack` | `Stack`, `LinkedStack` | ADT stack dan implementasinya |
| `rakit.queue` | `Queue`, `LinkedQueue` | ADT queue dan implementasinya |
| `rakit.sort` | `Sorting` | Lima algoritma sorting |
| `rakit.tree` | `BinarySearchTree` | Binary search tree dan traversal |
| `rakit.graph` | `Graph` | Graph, BFS, DFS, Dijkstra, dan Prim |
| `rakit.demo` | `Demo` | Contoh pemakaian semua topik |
| `rakit.test` | `TestAll` | Pengujian otomatis |

`rakit.demo` dan `rakit.test` hanya untuk contoh dan pengujian, jadi tidak dibahas di bawah.

## `rakit.list.SinglyLinkedList<T>`

```java
public class SinglyLinkedList<T> implements Iterable<T>
```

Linked list satu arah yang menyimpan `head` dan `tail`. Nilai `null` tidak didukung.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public SinglyLinkedList()` | Membuat list kosong | O(1) |
| `public void addFirst(T value)` | Menambah nilai di depan | O(1) |
| `public void addLast(T value)` | Menambah nilai di belakang | O(1) |
| `public void insert(int index, T value)` | Menyisipkan nilai pada posisi index | O(n) |
| `public T get(int index)` | Mengembalikan nilai pada posisi index | O(n) |
| `public T removeFirst()` | Menghapus dan mengembalikan nilai pertama | O(1) |
| `public T remove(int index)` | Menghapus dan mengembalikan nilai pada posisi index | O(n) |
| `public int indexOf(T value)` | Mengembalikan posisi pertama nilai, atau -1 jika tidak ada | O(n) |
| `public void reverse()` | Membalik urutan list | O(n) |
| `public int size()` | Mengembalikan banyak data | O(1) |
| `public boolean isEmpty()` | Mengecek apakah list kosong | O(1) |
| `public Iterator<T> iterator()` | Membuat list bisa dipakai di for-each | O(1) |
| `public String toString()` | Mengembalikan isi list sebagai teks, misalnya [a -> b] | O(n) |

Exception:

- `IndexOutOfBoundsException`: index di luar batas pada `insert`, `get`, dan `remove`.
- `NoSuchElementException`: `removeFirst` dipanggil saat list kosong.

Contoh:

```java
SinglyLinkedList<String> tugas = new SinglyLinkedList<>();
tugas.addLast("kuis");
tugas.addLast("laporan");
tugas.insert(1, "praktikum");
System.out.println(tugas); // [kuis -> praktikum -> laporan]
```

## `rakit.stack.Stack<T>`

```java
public interface Stack<T>
```

ADT stack dengan aturan LIFO. Interface ini hanya berisi daftar operasi.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `void push(T value)` | Menaruh nilai di puncak | O(1) |
| `T pop()` | Menghapus dan mengembalikan nilai di puncak | O(1) |
| `T peek()` | Melihat nilai di puncak tanpa menghapusnya | O(1) |
| `int size()` | Mengembalikan banyak data | O(1) |
| `boolean isEmpty()` | Mengecek apakah stack kosong | O(1) |

## `rakit.stack.LinkedStack<T>`

```java
public class LinkedStack<T> implements Stack<T>
```

Implementasi `Stack` dengan `SinglyLinkedList`. Puncak stack adalah data pertama di list. Semua method dari `Stack` tersedia, ditambah:

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public LinkedStack()` | Membuat stack kosong | O(1) |
| `public String toString()` | Mengembalikan isi stack dari puncak ke dasar | O(n) |

Exception:

- `NoSuchElementException`: `pop` atau `peek` dipanggil saat stack kosong.

Contoh:

```java
Stack<String> stack = new LinkedStack<>();
stack.push("a");
stack.push("b");
System.out.println(stack.pop()); // b
```

## `rakit.queue.Queue<T>`

```java
public interface Queue<T>
```

ADT queue dengan aturan FIFO. Interface ini hanya berisi daftar operasi.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `void enqueue(T value)` | Memasukkan nilai di belakang | O(1) |
| `T dequeue()` | Menghapus dan mengembalikan nilai terdepan | O(1) |
| `T peek()` | Melihat nilai terdepan tanpa menghapusnya | O(1) |
| `int size()` | Mengembalikan banyak data | O(1) |
| `boolean isEmpty()` | Mengecek apakah queue kosong | O(1) |

## `rakit.queue.LinkedQueue<T>`

```java
public class LinkedQueue<T> implements Queue<T>
```

Implementasi `Queue` dengan `SinglyLinkedList`. Data masuk lewat `tail` dan keluar lewat `head`. Semua method dari `Queue` tersedia, ditambah:

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public LinkedQueue()` | Membuat queue kosong | O(1) |
| `public String toString()` | Mengembalikan isi queue dari depan ke belakang | O(n) |

Exception:

- `NoSuchElementException`: `dequeue` atau `peek` dipanggil saat queue kosong.

Contoh:

```java
Queue<String> queue = new LinkedQueue<>();
queue.enqueue("a");
queue.enqueue("b");
System.out.println(queue.dequeue()); // a
```

## `rakit.sort.Sorting`

```java
public class Sorting
```

Kumpulan method static yang mengurutkan `int[]` dari kecil ke besar. Array yang diberikan langsung berubah. Kompleksitas yang ditulis adalah rata-rata.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public static void bubble(int[] data)` | Menukar data bersebelahan yang salah urut | O(n²) |
| `public static void selection(int[] data)` | Memilih data terkecil lalu menaruhnya di depan | O(n²) |
| `public static void insertion(int[] data)` | Menyisipkan data ke posisi yang tepat | O(n²) |
| `public static void merge(int[] data)` | Membagi dua, mengurutkan, lalu menggabungkan | O(n log n) |
| `public static void quick(int[] data)` | Memisahkan data berdasarkan pivot | O(n log n) |

Contoh:

```java
int[] angka = {42, 7, 19};
Sorting.merge(angka);
System.out.println(Arrays.toString(angka)); // [7, 19, 42]
```

## `rakit.tree.BinarySearchTree<T>`

```java
public class BinarySearchTree<T extends Comparable<T>>
```

Binary search tree tanpa nilai kembar. h adalah tinggi tree.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public BinarySearchTree()` | Membuat tree kosong | O(1) |
| `public void insert(T value)` | Menambah nilai; nilai kembar diabaikan | O(h) |
| `public boolean contains(T value)` | Mengecek apakah nilai ada di tree | O(h) |
| `public void remove(T value)` | Menghapus nilai; diabaikan jika nilainya tidak ada | O(h) |
| `public T min()` | Mengembalikan nilai terkecil | O(h) |
| `public SinglyLinkedList<T> inOrder()` | Traversal kiri, akar, kanan; hasilnya terurut | O(n) |
| `public SinglyLinkedList<T> preOrder()` | Traversal akar, kiri, kanan | O(n) |
| `public SinglyLinkedList<T> postOrder()` | Traversal kiri, kanan, akar | O(n) |
| `public SinglyLinkedList<T> levelOrder()` | Traversal per tingkat dari atas | O(n) |
| `public int height()` | Mengembalikan banyak tingkat; 0 jika kosong | O(n) |
| `public int size()` | Mengembalikan banyak data | O(1) |
| `public boolean isEmpty()` | Mengecek apakah tree kosong | O(1) |

Exception:

- `NoSuchElementException`: `min` dipanggil saat tree kosong.

Contoh:

```java
BinarySearchTree<Integer> tree = new BinarySearchTree<>();
tree.insert(50);
tree.insert(30);
tree.insert(70);
System.out.println(tree.inOrder()); // [30 -> 50 -> 70]
```

## `rakit.graph.Graph`

```java
public class Graph
```

Graph berbobot tidak berarah dengan adjacency matrix. Simpul diberi nama berupa teks. V adalah banyak simpul.

| Signature | Kegunaan | Kompleksitas |
| --- | --- | --- |
| `public Graph(String... names)` | Membuat graph dengan simpul yang disebutkan | O(V²) |
| `public void connect(String a, String b, int weight)` | Menghubungkan dua simpul; bobot lama diganti jika sudah terhubung | O(V) |
| `public SinglyLinkedList<String> bfs(String start)` | Menelusuri graph secara melebar | O(V²) |
| `public SinglyLinkedList<String> dfs(String start)` | Menelusuri graph secara mendalam | O(V²) |
| `public SinglyLinkedList<String> shortestPath(String start, String end)` | Mencari jalur terpendek dengan Dijkstra; list kosong jika tidak terjangkau | O(V²) |
| `public int pathLength(SinglyLinkedList<String> path)` | Menjumlahkan bobot sebuah jalur berisi k simpul | O(kV) |
| `public Graph minimumSpanningTree()` | Membuat graph baru berisi MST dengan algoritma Prim | O(V²) |
| `public int totalWeight()` | Menjumlahkan bobot semua sisi | O(V²) |
| `public String toString()` | Mengembalikan daftar sisi, misalnya A-B(3) | O(V²) |

Exception:

- `IllegalArgumentException`: nama simpul tidak ada, bobot tidak lebih dari 0, simpul dihubungkan ke dirinya sendiri, atau jalur pada `pathLength` tidak terhubung.
- `IllegalStateException`: `minimumSpanningTree` dipanggil pada graph yang terputus.

Contoh:

```java
Graph peta = new Graph("Rumah", "Pasar", "Kampus");
peta.connect("Rumah", "Pasar", 2);
peta.connect("Pasar", "Kampus", 3);
peta.connect("Rumah", "Kampus", 9);
System.out.println(peta.shortestPath("Rumah", "Kampus")); // [Rumah -> Pasar -> Kampus]
```
