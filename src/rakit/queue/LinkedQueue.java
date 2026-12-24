package rakit.queue;

import java.util.NoSuchElementException;
import rakit.list.SinglyLinkedList;

/** Queue yang memakai linked list. Masuk di belakang, keluar dari depan. */
public class LinkedQueue<T> implements Queue<T> {

    private final SinglyLinkedList<T> items = new SinglyLinkedList<>();

    /** Masuk di belakang, O(1). */
    @Override
    public void enqueue(T value) {
        items.addLast(value);
    }

    /** Keluar dari depan, O(1). */
    @Override
    public T dequeue() {
        checkNotEmpty();
        return items.removeFirst();
    }

    /** Melihat yang terdepan tanpa menghapus, O(1). */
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
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        return items.toString();
    }

    private void checkNotEmpty() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("queue kosong");
        }
    }
}
