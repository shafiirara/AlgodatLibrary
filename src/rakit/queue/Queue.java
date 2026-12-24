package rakit.queue;

/**
 * ADT antrean. Urutan keluarnya ditentukan implementasi: FIFO untuk
 * LinkedQueue dan ArrayQueue, berdasarkan prioritas untuk PriorityQueue.
 *
 * @param <T> tipe elemen
 */
public interface Queue<T> {

    /** Memasukkan elemen ke antrean. */
    void enqueue(T value);

    /**
     * Mengeluarkan elemen yang mendapat giliran.
     *
     * @throws java.util.NoSuchElementException jika kosong
     */
    T dequeue();

    /**
     * Melihat elemen yang mendapat giliran tanpa mengeluarkannya.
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
