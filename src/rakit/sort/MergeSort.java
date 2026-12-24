package rakit.sort;

import java.util.Comparator;

/**
 * Membagi dua, mengurutkan tiap bagian, lalu menggabungkannya. Stabil.
 * Selalu O(n log n) dengan satu array bantu berukuran n.
 */
public final class MergeSort implements Sorter {

    @Override
    public <T> void sort(T[] data, Comparator<? super T> order) {
        split(data, data.clone(), 0, data.length, order);
    }

    /** Mengurutkan data[from..to), to tidak termasuk. */
    private <T> void split(T[] data, T[] buffer, int from, int to, Comparator<? super T> order) {
        if (to - from < 2) {
            return;
        }
        int middle = (from + to) >>> 1;
        split(data, buffer, from, middle, order);
        split(data, buffer, middle, to, order);

        System.arraycopy(data, from, buffer, from, to - from);
        int left = from;
        int right = middle;
        for (int i = from; i < to; i++) {
            boolean takeLeft = right == to
                    || (left < middle && order.compare(buffer[left], buffer[right]) <= 0);
            data[i] = takeLeft ? buffer[left++] : buffer[right++];
        }
    }
}
