package rakit.queue;

import java.util.Comparator;
import java.util.NoSuchElementException;
import rakit.heap.BinaryHeap;

/**
 * Antrean prioritas di atas BinaryHeap. Elemen terkecil menurut comparator
 * keluar lebih dulu. Urutan antar elemen berprioritas sama tidak dijamin.
 */
public final class PriorityQueue<T> implements Queue<T> {

    private final BinaryHeap<T> heap;

    /** Membuat antrean yang prioritasnya ditentukan {@code order}. */
    public PriorityQueue(Comparator<? super T> order) {
        heap = new BinaryHeap<>(order);
    }

    @Override
    public void enqueue(T value) {
        heap.insert(value);
    }

    @Override
    public T dequeue() {
        checkNotEmpty();
        return heap.extractTop();
    }

    @Override
    public T peek() {
        checkNotEmpty();
        return heap.top();
    }

    @Override
    public int size() {
        return heap.size();
    }

    private void checkNotEmpty() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("antrean kosong");
        }
    }
}
