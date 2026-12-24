# Stack

[Kembali ke README utama](../../../README.md)

`Stack<T>` adalah ADT (interface) LIFO: yang terakhir masuk, pertama keluar. `LinkedStack<T>` mengimplementasikannya dengan `SinglyLinkedList`.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `push(value)` | Taruh di puncak | O(1) |
| `pop()` | Ambil dan hapus puncak | O(1) |
| `peek()` | Lihat puncak | O(1) |
| `size()`, `isEmpty()` | Ukuran | O(1) |

`pop()` dan `peek()` pada stack kosong melempar `NoSuchElementException`.

```java
Stack<String> stack = new LinkedStack<>();
stack.push("a");
stack.push("b");
System.out.println(stack.pop()); // b
```
