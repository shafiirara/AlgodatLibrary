# Tree

[Kembali ke README utama](../../../README.md)

`BinarySearchTree<T>`: nilai yang lebih kecil di kiri, yang lebih besar di kanan. Nilai kembar diabaikan. h adalah tinggi tree: sekitar log n jika datanya acak, n jika datanya dimasukkan sudah urut.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `insert(value)` | Tambah nilai | O(h) |
| `contains(value)` | Cari nilai | O(h) |
| `remove(value)` | Hapus nilai | O(h) |
| `min()` | Nilai terkecil | O(h) |
| `inOrder()` | Kiri, akar, kanan (urut naik) | O(n) |
| `preOrder()` | Akar, kiri, kanan | O(n) |
| `postOrder()` | Kiri, kanan, akar | O(n) |
| `levelOrder()` | Tingkat demi tingkat, memakai queue | O(n) |
| `height()` | Banyak tingkat | O(n) |
| `size()`, `isEmpty()` | Ukuran | O(1) |

`min()` pada tree kosong melempar `NoSuchElementException`.

```java
BinarySearchTree<Integer> tree = new BinarySearchTree<>();
tree.insert(50);
tree.insert(30);
tree.insert(70);
System.out.println(tree.inOrder()); // [30 -> 50 -> 70]
```
