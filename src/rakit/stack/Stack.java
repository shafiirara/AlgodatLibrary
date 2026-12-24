package rakit.stack;

/**
 * ADT tumpukan (LIFO): yang terakhir masuk adalah yang pertama keluar.
 *
 * @param <T> tipe elemen
 */
public interface Stack<T> {

    /** Menaruh elemen di puncak. */
    void push(T value);

    /**
     * Mengambil dan menghapus elemen puncak.
     *
     * @throws java.util.NoSuchElementException jika kosong
     */
    T pop();

    /**
     * Melihat elemen puncak tanpa menghapusnya.
     *
     * @throws java.util.NoSuchElementException jika kosong
     */
    T peek();

    /** Banyaknya elemen. */
    int size();

    /** Mengembalikan true jika tidak ada elemen. */
    default boolean isEmpty() {
        return size() == 0;
    }
}
