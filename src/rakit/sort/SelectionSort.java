package rakit.sort;

import java.util.Comparator;

/**
 * Memilih elemen terkecil dari sisa data lalu menaruhnya di depan. Tidak stabil.
 * Selalu O(n^2) perbandingan, tetapi paling banyak n-1 pertukaran. Memori O(1).
 */
public final class SelectionSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        for (int start = 0; start < data.length - 1; start++) {
            int smallest = start;
            for (int i = start + 1; i < data.length; i++) {
                if (order.compare(data[i], data[smallest]) < 0) {
                    smallest = i;
                }
            }
            T temporary = data[start];
            data[start] = data[smallest];
            data[smallest] = temporary;
        }
    }
}
