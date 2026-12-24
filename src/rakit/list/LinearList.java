package rakit.list;

import java.util.Objects;

/**
 * ADT daftar berurutan: setiap elemen punya posisi (indeks) mulai dari 0.
 *
 * <p>Interface ini hanya menjelaskan APA yang bisa dilakukan sebuah daftar.
 * BAGAIMANA caranya ditentukan oleh kelas yang mengimplementasikannya.
 *
 * @param <T> tipe elemen
 */
public interface LinearList<T> extends Iterable<T> {

    /** Menambah elemen di depan. */
    void addFirst(T value);

    /** Menambah elemen di belakang. */
    void addLast(T value);

    /**
     * Menyisipkan elemen sehingga berada pada posisi {@code index}.
     *
     * @throws IndexOutOfBoundsException jika index di luar 0..size()
     */
    void insert(int index, T value);

    /** Mengambil elemen pada posisi {@code index} tanpa menghapusnya. */
    T get(int index);

    /** Mengganti elemen pada {@code index} dan mengembalikan nilai lamanya. */
    T set(int index, T value);

    /**
     * Menghapus dan mengembalikan elemen terdepan.
     *
     * @throws java.util.NoSuchElementException jika daftar kosong
     */
    T removeFirst();

    /**
     * Menghapus dan mengembalikan elemen terakhir.
     *
     * @throws java.util.NoSuchElementException jika daftar kosong
     */
    T removeLast();

    /** Menghapus dan mengembalikan elemen pada posisi {@code index}. */
    T removeAt(int index);

    /** Banyaknya elemen. */
    int size();

    /** Mengosongkan daftar. */
    void clear();

    /** Mengembalikan true jika tidak ada elemen. */
    default boolean isEmpty() {
        return size() == 0;
    }

    /** Posisi pertama {@code value}, atau -1 jika tidak ditemukan. */
    default int indexOf(T value) {
        int index = 0;
        for (T item : this) {
            if (Objects.equals(item, value)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /** Mengembalikan true jika {@code value} ada di dalam daftar. */
    default boolean contains(T value) {
        return indexOf(value) >= 0;
    }
}
