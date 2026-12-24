package rakit.sort;

import java.util.Comparator;
import java.util.Random;

/**
 * Membagi data menjadi tiga bagian terhadap pivot: lebih kecil, sama, lebih
 * besar. Tidak stabil. Rata-rata O(n log n), terburuk O(n^2).
 *
 * <p>Pivot dipilih acak supaya data yang sudah terurut atau terbalik tidak
 * menjadi kasus terburuk. Rekursi hanya dilakukan pada bagian yang lebih
 * pendek, sehingga memori tumpukan paling banyak O(log n).
 */
public final class QuickSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        // Benih tetap: hasil pengukuran bisa diulang persis.
        sortRange(data, 0, data.length - 1, order, new Random(data.length));
    }

    private <T> void sortRange(T[] data, int low, int high, Comparator<? super T> order,
                               Random random) {
        while (low < high) {
            T pivot = data[low + random.nextInt(high - low + 1)];
            int smaller = low;
            int larger = high;
            int i = low;
            while (i <= larger) {
                int comparison = order.compare(data[i], pivot);
                if (comparison < 0) {
                    swap(data, smaller++, i++);
                } else if (comparison > 0) {
                    swap(data, i, larger--);
                } else {
                    i++;
                }
            }
            if (smaller - low < high - larger) {
                sortRange(data, low, smaller - 1, order, random);
                low = larger + 1;
            } else {
                sortRange(data, larger + 1, high, order, random);
                high = smaller - 1;
            }
        }
    }

    private static <T> void swap(T[] data, int a, int b) {
        T temporary = data[a];
        data[a] = data[b];
        data[b] = temporary;
    }
}
