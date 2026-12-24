package rakit.sort;

import java.util.Comparator;
import rakit.heap.BinaryHeap;

/**
 * Memasukkan semua data ke BinaryHeap lalu mengambilnya satu per satu.
 * Tidak stabil. Selalu O(n log n), memori O(n) karena heap memakai array sendiri.
 */
public final class HeapSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        BinaryHeap<T> heap = new BinaryHeap<>(data, order);
        for (int i = 0; i < data.length; i++) {
            data[i] = heap.extractTop();
        }
    }
}
