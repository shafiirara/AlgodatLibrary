package rakit.stack;

import java.util.NoSuchElementException;
import rakit.list.SinglyLinkedList;

/** Stack yang memakai linked list. Elemen pertama list adalah puncak stack. */
public class LinkedStack<T> implements Stack<T> {

    private final SinglyLinkedList<T> items = new SinglyLinkedList<>();

    /** Menaruh di puncak, O(1). */
    @Override
    public void push(T value) {
        items.addFirst(value);
    }

    /** Mengambil dan menghapus puncak, O(1). */
    @Override
    public T pop() {
        checkNotEmpty();
        return items.removeFirst();
    }

    /** Melihat puncak tanpa menghapus, O(1). */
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
            throw new NoSuchElementException("stack kosong");
        }
    }
}
