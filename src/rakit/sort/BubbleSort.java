package rakit.sort;

import java.util.Comparator;

/**
 * Menukar tetangga yang salah urut berulang kali. Stabil.
 * Terbaik O(n) jika sudah terurut, terburuk O(n^2), memori O(1).
 */
public final class BubbleSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        int end = data.length - 1;
        while (end > 0) {
            int lastSwap = 0;
            for (int i = 0; i < end; i++) {
                if (order.compare(data[i], data[i + 1]) > 0) {
                    T temporary = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = temporary;
                    lastSwap = i;
                }
            }
            end = lastSwap; // setelah pertukaran terakhir semuanya sudah terurut
        }
    }
}
