# Linked list

[Kembali ke README utama](../../../README.md)

`SinglyLinkedList<T>`: setiap node hanya mengenal node sesudahnya. List menyimpan `head` dan `tail`. Nilai `null` tidak didukung.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `addFirst(value)` | Tambah di depan | O(1) |
| `addLast(value)` | Tambah di belakang | O(1) |
| `insert(index, value)` | Sisipkan di posisi tertentu | O(n) |
| `get(index)` | Ambil nilai | O(n) |
| `removeFirst()` | Hapus elemen pertama | O(1) |
| `remove(index)` | Hapus di posisi tertentu | O(n) |
| `indexOf(value)` | Cari posisi, -1 jika tidak ada | O(n) |
| `reverse()` | Balik urutan | O(n) |
| `size()`, `isEmpty()` | Ukuran | O(1) |

Indeks yang salah melempar `IndexOutOfBoundsException`. `removeFirst()` pada list kosong melempar `NoSuchElementException`.

```java
SinglyLinkedList<String> tugas = new SinglyLinkedList<>();
tugas.addLast("kuis");
tugas.addLast("laporan");
tugas.insert(1, "praktikum");
System.out.println(tugas); // [kuis -> praktikum -> laporan]
```
