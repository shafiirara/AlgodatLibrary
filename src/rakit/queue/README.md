# Queue

[Kembali ke README utama](../../../README.md)

`Queue<T>` adalah ADT (interface) FIFO: yang pertama masuk, pertama keluar. `LinkedQueue<T>` mengimplementasikannya dengan `SinglyLinkedList`.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `enqueue(value)` | Masuk di belakang | O(1) |
| `dequeue()` | Keluar dari depan | O(1) |
| `peek()` | Lihat yang terdepan | O(1) |
| `size()`, `isEmpty()` | Ukuran | O(1) |

`dequeue()` dan `peek()` pada queue kosong melempar `NoSuchElementException`.

```java
Queue<String> queue = new LinkedQueue<>();
queue.enqueue("a");
queue.enqueue("b");
System.out.println(queue.dequeue()); // a
```
