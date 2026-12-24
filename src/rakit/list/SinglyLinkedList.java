package rakit.list;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Linked list satu arah. Setiap node hanya mengenal node sesudahnya.
 *
 * <p>Invarian: jika kosong, head dan tail bernilai null; jika tidak kosong,
 * tail.next selalu null.
 */
public final class SinglyLinkedList<T> extends BaseList<T> {

    private static final class Node<T> {
        T value;
        Node<T> next;

        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    @Override
    public void addFirst(T value) {
        head = new Node<>(value, head);
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    @Override
    public void addLast(T value) {
        Node<T> node = new Node<>(value, null);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    @Override
    protected void insertMiddle(int index, T value) {
        Node<T> before = nodeAt(index - 1);
        before.next = new Node<>(value, before.next);
        size++;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return index == size - 1 ? tail.value : nodeAt(index).value;
    }

    @Override
    public T set(int index, T value) {
        checkIndex(index);
        Node<T> node = nodeAt(index);
        T old = node.value;
        node.value = value;
        return old;
    }

    @Override
    public T removeFirst() {
        checkNotEmpty();
        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    /** O(n): node sebelum tail harus dicari dari depan. */
    @Override
    public T removeLast() {
        checkNotEmpty();
        if (size == 1) {
            return removeFirst();
        }
        T value = tail.value;
        tail = nodeAt(size - 2);
        tail.next = null;
        size--;
        return value;
    }

    @Override
    protected T removeMiddle(int index) {
        Node<T> before = nodeAt(index - 1);
        T value = before.next.value;
        before.next = before.next.next;
        size--;
        return value;
    }

    /** Membalik urutan daftar tanpa membuat node baru: O(n) waktu, O(1) memori. */
    public void reverse() {
        Node<T> previous = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }
        head = previous;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cursor = head;

            @Override
            public boolean hasNext() {
                return cursor != null;
            }

            @Override
            public T next() {
                if (cursor == null) {
                    throw new NoSuchElementException();
                }
                T value = cursor.value;
                cursor = cursor.next;
                return value;
            }
        };
    }

    private Node<T> nodeAt(int index) {
        Node<T> node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }
}
