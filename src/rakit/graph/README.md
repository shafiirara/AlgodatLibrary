# Graph

[Kembali ke README utama](../../../README.md)

`Graph`: graph berbobot tidak berarah yang disimpan sebagai adjacency matrix. Simpul diberi nama berupa teks. V adalah jumlah simpul.

| Method | Kegunaan | Waktu |
| --- | --- | --- |
| `new Graph("A", "B", ...)` | Buat graph dengan simpul yang disebutkan | O(V²) |
| `connect(a, b, weight)` | Hubungkan dua simpul, bobot harus lebih dari 0 | O(V) |
| `bfs(start)` | Telusuri melebar dengan queue | O(V²) |
| `dfs(start)` | Telusuri mendalam dengan rekursi | O(V²) |
| `shortestPath(start, end)` | Jalur terpendek (Dijkstra) | O(V²) |
| `pathLength(path)` | Total bobot sebuah jalur | O(V · panjang jalur) |
| `minimumSpanningTree()` | MST (Prim), hasilnya graph baru | O(V²) |
| `totalWeight()` | Jumlah bobot semua sisi | O(V²) |

Nama simpul yang tidak ada melempar `IllegalArgumentException`. `minimumSpanningTree()` pada graph terputus melempar `IllegalStateException`. `shortestPath()` mengembalikan list kosong jika tujuan tidak terjangkau.

```java
Graph peta = new Graph("Rumah", "Pasar", "Kampus");
peta.connect("Rumah", "Pasar", 2);
peta.connect("Pasar", "Kampus", 3);
peta.connect("Rumah", "Kampus", 9);
System.out.println(peta.shortestPath("Rumah", "Kampus")); // [Rumah -> Pasar -> Kampus]
```
