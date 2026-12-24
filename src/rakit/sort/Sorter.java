package rakit.sort;

import java.util.Comparator;

/**
 * Kontrak untuk semua algoritma pengurutan. Karena setiap algoritma memakai
 * kontrak yang sama, algoritma bisa ditukar tanpa mengubah kode pemanggil.
 */
public interface Sorter {

    /** Mengurutkan array langsung di tempat menurut {@code order}. */
    <T> void sort(T[] data, Comparator<? super T> order);

    /** Mengurutkan array secara menaik. */
    default <T extends Comparable<? super T>> void sort(T[] data) {
        sort(data, Comparator.naturalOrder());
    }

    /** Memeriksa apakah array sudah terurut menurut {@code order}. */
    static <T> boolean isSorted(T[] data, Comparator<? super T> order) {
        for (int i = 1; i < data.length; i++) {
            if (order.compare(data[i - 1], data[i]) > 0) {
                return false;
            }
        }
        return true;
    }
}
