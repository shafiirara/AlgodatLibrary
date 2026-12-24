# Laporan Teknis RakitDS

[README](../README.md) · **Laporan teknis** · [Dokumentasi API](API.md)

Proyek Akhir Algoritma dan Struktur Data
**[AZZAHRA SHAFIRA RACHMAN] · [F1D02510040] · [A 2025]**

## 1. Pendahuluan

RakitDS adalah library Java yang mengimplementasikan struktur data dan algoritma yang dipelajari dalam mata kuliah ini: linked list, stack, queue, sorting, tree, dan graph. Tujuannya ada tiga:

1. mengimplementasikan setiap topik dari nol, tanpa koleksi `java.util` seperti `ArrayList`, `HashMap`, atau `PriorityQueue`;
2. memisahkan ADT (apa yang bisa dilakukan) dari implementasinya (bagaimana melakukannya);
3. membuktikan kebenaran dengan pengujian otomatis dan membandingkan teori kompleksitas dengan hasil pengukuran.

Dari `java.util` library hanya memakai kontrak dan alat bantu, yaitu `Iterator`, `Comparator`, `Objects`, `NoSuchElementException`, `Random` untuk pivot QuickSort, dan `Arrays` untuk menyalin atau mengisi array.

## 2. Rancangan Library dan ADT

### 2.1 Pembagian package

Library terdiri atas 7 package. Panah pada Gambar 1 berarti "memakai". Tidak ada dua package yang saling bergantung, sehingga setiap package bisa dipahami setelah package di bawahnya.

![Gambar 1. Ketergantungan antar package](gambar/dependensi.png)

*Gambar 1. Ketergantungan antar package*

Struktur sederhana dipakai ulang oleh struktur yang lebih rumit. Contohnya, Dijkstra memakai `PriorityQueue`, `PriorityQueue` memakai `BinaryHeap`, dan Kruskal memakai `MergeSort`.

### 2.2 ADT dan implementasi

| ADT (interface) | Operasi inti | Implementasi |
| --- | --- | --- |
| `LinearList<T>` | `addFirst`, `addLast`, `insert`, `get`, `set`, `removeAt` | `SinglyLinkedList`, `DoublyLinkedList`, `CircularLinkedList` |
| `Stack<T>` | `push`, `pop`, `peek` | `LinkedStack`, `ArrayStack` |
| `Queue<T>` | `enqueue`, `dequeue`, `peek` | `LinkedQueue`, `ArrayQueue`, `PriorityQueue` |
| `Sorter` | `sort` | Enam algoritma sorting |

Kode pemanggil cukup mengenal interface. Mengganti `new LinkedStack<>()` menjadi `new ArrayStack<>()` tidak mengubah baris lain.

### 2.3 Keputusan rancangan

| Keputusan | Alasan |
| --- | --- |
| Semua struktur generic (`<T>`) | Kesalahan tipe ditemukan saat kompilasi, tanpa casting di sisi pemakai |
| Kelas node bersifat `private` | Pemakai tidak bisa merusak sambungan antar node |
| Kesalahan dilaporkan lewat exception | Kesalahan tidak terlewat seperti jika hanya dicetak atau mengembalikan `null` |
| Library tidak mencetak ke layar | Hasil bisa diuji otomatis dan dipakai program apa pun |
| `BaseList` menampung kasus ujung | Pemeriksaan indeks ditulis sekali untuk tiga linked list |
| `DoublyLinkedList` memakai sentinel | Menyambung dan melepas node tidak perlu memeriksa `null` |
| `CircularLinkedList` hanya menyimpan `last` | Elemen pertama selalu `last.next`, jadi kedua ujung tercapai dalam O(1) |
| Traversal tree dan graph iteratif | Pohon yang sangat miring tidak menyebabkan `StackOverflowError` |

## 3. Cara Kerja Algoritma Utama

**Infix ke postfix (shunting-yard).** Angka langsung masuk ke hasil. Operator ditahan di stack dan dikeluarkan ketika datang operator dengan prioritas sama atau lebih rendah. Operator `^` dikerjakan dari kanan, sehingga `2^3^2` bernilai 512, bukan 64. Program juga mencatat apakah posisi berikutnya seharusnya angka atau operator, sehingga masukan seperti `3 4 +` ditolak.

**Penghapusan pada BST.** Node dengan nol atau satu anak diganti langsung oleh anaknya. Untuk node dengan dua anak, nilainya diganti dengan nilai terkecil di subpohon kanan, lalu node asal nilai itu yang dihapus. Urutan in-order tetap terjaga.

**QuickSort.** Data dibagi menjadi tiga bagian: lebih kecil, sama, dan lebih besar dari pivot. Pivot dipilih acak supaya data yang sudah terurut tidak menjadi kasus terburuk. Rekursi hanya dilakukan pada bagian yang lebih pendek supaya memori tumpukan paling banyak O(log n).

**Deteksi siklus.** Untuk graf berarah dipakai algoritma Kahn: simpul tanpa sisi masuk dilepas satu per satu, dan jika ada simpul yang tidak pernah bisa dilepas, berarti ada siklus. Untuk graf tidak berarah dipakai union-find: jika sebuah sisi menghubungkan dua simpul yang sudah sekelompok, sisi itu menutup siklus.

**Dijkstra.** Simpul dengan jarak sementara terkecil diambil dari antrean prioritas, lalu jarak tetangganya diperbarui. Catatan lama yang sudah kalah pendek dilewati. Bobot negatif ditolak karena membuat hasil Dijkstra tidak dapat dipercaya.

**Kruskal dan Prim.** Kruskal mengurutkan semua sisi lalu mengambil yang termurah selama tidak membentuk siklus. Prim menumbuhkan satu pohon dengan sisi termurah yang keluar dari pohon. Untuk graf terputus, keduanya menghasilkan hutan dan `connected()` bernilai false.

## 4. Kompleksitas

n adalah jumlah elemen, h tinggi pohon, V jumlah simpul, dan E jumlah sisi.

| Struktur atau algoritma | Operasi | Waktu | Memori tambahan |
| --- | --- | --- | --- |
| Singly dan circular linked list | Tambah di kedua ujung, hapus depan | O(1) | O(1) |
| Singly dan circular linked list | Hapus belakang, akses indeks | O(n) | O(1) |
| Doubly linked list | Tambah dan hapus di kedua ujung | O(1) | O(1) |
| Doubly linked list | Akses indeks | O(n), maksimal n/2 langkah | O(1) |
| Stack | `push`, `pop`, `peek` | O(1)* | O(1)* |
| Queue FIFO | `enqueue`, `dequeue`, `peek` | O(1)* | O(1)* |
| PriorityQueue dan BinaryHeap | Tambah, ambil | O(log n) | O(1)* |
| BinaryHeap | Bangun dari array | O(n) | O(n) |
| Bubble dan insertion sort | Terbaik / terburuk | O(n) / O(n²) | O(1) |
| Selection sort | Semua kasus | O(n²) | O(1) |
| Merge sort | Semua kasus | O(n log n) | O(n) |
| Quick sort | Rata-rata / terburuk | O(n log n) / O(n²) | O(log n) |
| Heap sort | Terburuk | O(n log n) | O(n) |
| BST | Cari, tambah, hapus | O(h) | O(1) |
| BST | Traversal | O(n) | O(n) |
| BFS, DFS, urutan topologis | Seluruh graf | O(V + E) | O(V + E) |
| Dijkstra | Satu asal | O((V + E) log E) | O(V + E) |
| Kruskal dan Prim | Seluruh graf | O(V + E log E) | O(V + E) |

\* Rata-rata per operasi (amortized) untuk versi array, karena sesekali array harus diperbesar.

## 5. Pengujian dan Evaluasi

### 5.1 Pengujian kebenaran

Pengujian ditulis tanpa JUnit supaya proyek tetap bebas dari library luar. Selain contoh yang dihitung tangan, hasil library dibandingkan dengan pembanding independen pada data acak. Benih acak dibuat tetap agar hasil bisa diulang.

| Package | Yang diuji | Pembanding | Lulus |
| --- | --- | --- | ---: |
| list | Kosong, batas indeks, `null`, `reverse`, `backward`, `rotate`, 3.000 operasi acak per kelas | `ArrayList` | 54/54 |
| stack | Kosong, 5.000 operasi acak per kelas, 10 ekspresi salah, bagi nol | `ArrayDeque` | 37/37 |
| queue | Kosong, array berputar dan membesar, 5.000 operasi acak per kelas | `ArrayDeque`, `PriorityQueue` Java | 22/22 |
| sort | Kosong, satu elemen, terurut, terbalik, kembar, 50 data acak per algoritma, kestabilan | `Arrays.sort` | 343/343 |
| tree dan heap | Hapus daun, satu anak, dan dua anak, pohon miring 20.000 node, 5.000 operasi acak | `TreeSet`, `Arrays.sort` | 28/28 |
| graph | Siklus, self-loop, sisi ganda, graf terputus, bobot negatif, 60 graf acak untuk Dijkstra dan 60 untuk MST | Floyd-Warshall, mencoba semua himpunan sisi | 152/152 |
| **Total** | | | **636/636** |

Untuk memeriksa mutu pengujian itu sendiri, sepuluh kesalahan sengaja dimasukkan ke kode satu per satu, misalnya menghapus pembaruan `prev` atau melewatkan pengurutan pada Kruskal. Kesepuluhnya terdeteksi oleh pengujian.

### 5.2 Pengukuran sorting

Jumlah perbandingan elemen dihitung oleh program, sehingga hasilnya sama di komputer mana pun.

| Algoritma | Acak, n = 1.000 | Acak, n = 10.000 | Terurut, n = 10.000 | Terbalik, n = 10.000 |
| --- | ---: | ---: | ---: | ---: |
| Bubble sort | 497.795 | 49.971.229 | 9.999 | 49.995.000 |
| Selection sort | 499.500 | 49.995.000 | 49.995.000 | 49.995.000 |
| Insertion sort | 248.780 | 25.149.125 | 9.999 | 49.995.000 |
| Merge sort | 8.722 | 120.386 | 64.608 | 69.008 |
| Quick sort | 11.606 | 156.333 | 156.903 | 162.082 |
| Heap sort | 16.837 | 235.488 | 226.682 | 244.460 |

Ketika n naik 10 kali, tiga algoritma sederhana membutuhkan sekitar 100 kali lebih banyak perbandingan, sesuai O(n²). Merge, quick, dan heap sort hanya naik sekitar 13 sampai 14 kali, sesuai O(n log n). Bubble dan insertion sort hanya butuh n - 1 perbandingan jika data sudah terurut.

Waktu berikut adalah median dari 7 kali percobaan pada data acak. Angkanya bergantung pada komputer dan bisa berubah setiap kali dijalankan.

| Algoritma | n = 1.000 (ms) | n = 10.000 (ms) |
| --- | ---: | ---: |
| Bubble sort | 1,62 | 257,41 |
| Selection sort | 0,94 | 81,85 |
| Insertion sort | 0,44 | 48,26 |
| Merge sort | 0,08 | 1,32 |
| Quick sort | 0,10 | 1,75 |
| Heap sort | 0,11 | 1,65 |

*Lingkungan: OpenJDK 21, Linux, Intel Xeon 2,1 GHz (server cloud). Bisa diulang dengan `rakit.bench.Benchmark`.*

### 5.3 Pengaruh pilihan struktur data

| Percobaan | Hasil |
| --- | --- |
| Tinggi BST, 10.000 nilai urutan acak | 28 tingkat |
| Tinggi BST, 10.000 nilai urutan terurut | 10.000 tingkat |
| `removeLast` 20.000 kali, singly linked list | 326,78 ms |
| `removeLast` 20.000 kali, doubly linked list | 0,20 ms |

BST yang diisi data terurut berubah menjadi seperti linked list, sehingga pencariannya O(n). Doubly linked list jauh lebih cepat untuk menghapus dari belakang karena langsung mengenal node sebelumnya, sedangkan singly linked list harus berjalan dari depan setiap kali.

## 6. Packaging

Skrip `build.sh` dan `build.bat` menjalankan tiga langkah: kompilasi, pengujian, lalu pembuatan `out/rakit-ds-1.0.0.jar`. Skrip berhenti sebelum membuat JAR jika ada pengujian yang gagal. Kompilasi memakai `--release 17 -Xlint:all` dan selesai tanpa error maupun peringatan. JAR berisi library dan demo; file hasil kompilasi tidak ikut masuk ke repository karena sudah tercantum di `.gitignore`. Langkah lengkapnya ada di [README](../README.md).

## 7. Keterbatasan

- BST tidak menyeimbangkan diri. AVL atau red-black tree akan mencegah kasus pohon miring.
- Pencarian label simpul pada `Graph` adalah O(V) karena library belum mempunyai hash table. Algoritma graf tidak terpengaruh karena bekerja dengan nomor simpul.
- `Graph` belum mempunyai operasi hapus simpul dan hapus sisi.
- `Expression` belum mendukung minus di depan angka, seperti `-5`.
- Struktur data tidak dirancang untuk dipakai beberapa thread sekaligus.

## 8. Kesimpulan

RakitDS mencakup semua topik mata kuliah dalam 7 package dengan ADT yang terpisah dari implementasinya. Seluruh 636 pemeriksaan lulus, termasuk perbandingan dengan pembanding independen pada data acak. Hasil pengukuran sesuai dengan teori kompleksitas dan menunjukkan bahwa pilihan struktur data dapat mengubah waktu proses dari ratusan milidetik menjadi kurang dari satu milidetik.

## Referensi

1. T. H. Cormen, C. E. Leiserson, R. L. Rivest, dan C. Stein, *Introduction to Algorithms*, edisi ke-4. MIT Press, 2022.
2. R. Sedgewick dan K. Wayne, *Algorithms*, edisi ke-4. Addison-Wesley, 2011.
