package rakit.stack;

import java.util.NoSuchElementException;
import rakit.list.SinglyLinkedList;

/** Stack di atas SinglyLinkedList. Puncak tumpukan adalah elemen terdepan. */
public final class LinkedStack<T> implements Stack<T> {

    private final SinglyLinkedList<T> items = new SinglyLinkedList<>();

    @Override
    public void push(T value) {
        items.addFirst(value);
    }

    @Override
    public T pop() {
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

    /** Ditulis dari puncak ke dasar. */
    @Override
    public String toString() {
        return items.toString();
    }

    private void checkNotEmpty() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("stack kosong");
        }
    }
}
