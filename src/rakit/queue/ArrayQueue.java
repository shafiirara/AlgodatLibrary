package rakit.queue;

import java.util.NoSuchElementException;

/**
 * Antrean FIFO di atas array melingkar yang membesar sendiri.
 *
 * <p>Elemen ke-i berada di items[(front + i) % items.length], sehingga dequeue
 * cukup menggeser front dan tidak perlu menggeser isi array.
 */
public final class ArrayQueue<T> implements Queue<T> {

    private Object[] items;
    private int front;
    private int size;

    /** Membuat antrean dengan kapasitas awal 8. */
    public ArrayQueue() {
        this(8);
    }

    /**
     * Membuat antrean dengan kapasitas awal tertentu.
     *
     * @throws IllegalArgumentException jika kapasitas kurang dari 1
     */
    public ArrayQueue(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("kapasitas minimal 1");
        }
        items = new Object[initialCapacity];
    }

    @Override
    public void enqueue(T value) {
        if (size == items.length) {
            grow();
        }
        items[(front + size) % items.length] = value;
        size++;
    }

    @Override
    public T dequeue() {
        T value = peek();
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked") // array hanya diisi lewat enqueue(T)
    public T peek() {
        if (size == 0) {
            throw new NoSuchElementException("antrean kosong");
        }
        return (T) items[front];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            text.append(i > 0 ? ", " : "").append(items[(front + i) % items.length]);
        }
        return text.append(']').toString();
    }

    private void grow() {
        Object[] bigger = new Object[items.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = items[(front + i) % items.length];
        }
        items = bigger;
        front = 0;
    }
}
