package rakit.queue;

import java.util.NoSuchElementException;
import rakit.list.SinglyLinkedList;

/** Antrean FIFO di atas SinglyLinkedList: masuk di tail, keluar di head. */
public final class LinkedQueue<T> implements Queue<T> {

    private final SinglyLinkedList<T> items = new SinglyLinkedList<>();

    @Override
    public void enqueue(T value) {
        items.addLast(value);
    }

    @Override
    public T dequeue() {
        checkNotEmpty();
        return items.removeFirst();
    }

    @Override
    public T peek() {
        checkNotEmpty();
        return items.get(0);
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public String toString() {
        return items.toString();
    }

    private void checkNotEmpty() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("antrean kosong");
        }
    }
}
