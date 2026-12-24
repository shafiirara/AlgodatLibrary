package rakit.sort;

import java.util.Comparator;

/**
 * Menyisipkan tiap elemen ke posisi yang tepat di bagian kiri. Stabil.
 * Terbaik O(n) jika sudah terurut, terburuk O(n^2), memori O(1).
 */
public final class InsertionSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        for (int i = 1; i < data.length; i++) {
            T current = data[i];
            int hole = i;
            while (hole > 0 && order.compare(data[hole - 1], current) > 0) {
                data[hole] = data[hole - 1];
                hole--;
            }
            data[hole] = current;
        }
    }
}
