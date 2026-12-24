# Sorting

[Kembali ke README utama](../../../README.md)

Semua method ada di kelas `Sorting`, menerima `int[]`, dan mengubah array itu langsung menjadi urut naik.

| Method | Cara kerja | Terbaik | Rata-rata | Terburuk | Memori |
| --- | --- | --- | --- | --- | --- |
| `bubble(data)` | Tukar tetangga yang salah urut | O(n) | O(n²) | O(n²) | O(1) |
| `selection(data)` | Pilih yang terkecil, taruh di depan | O(n²) | O(n²) | O(n²) | O(1) |
| `insertion(data)` | Sisipkan ke posisi yang tepat | O(n) | O(n²) | O(n²) | O(1) |
| `merge(data)` | Bagi dua, urutkan, gabungkan | O(n log n) | O(n log n) | O(n log n) | O(n) |
| `quick(data)` | Pisahkan menurut pivot tengah | O(n log n) | O(n log n) | O(n²) | O(log n) rata-rata |

```java
int[] angka = {42, 7, 19};
Sorting.merge(angka);
System.out.println(Arrays.toString(angka)); // [7, 19, 42]
```
