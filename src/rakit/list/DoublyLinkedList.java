package rakit.list;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Linked list dua arah dengan satu node penjaga (sentinel).
 *
 * <p>Sentinel tidak menyimpan data. sentinel.next adalah elemen pertama dan
 * sentinel.prev adalah elemen terakhir. Saat kosong, sentinel menunjuk dirinya
 * sendiri. Karena setiap node selalu punya tetangga, sambung dan lepas node
 * tidak butuh percabangan untuk kasus null.
 */
public final class DoublyLinkedList<T> extends BaseList<T> {

    private static final class Node<T> {
        T value;
        Node<T> prev;
        Node<T> next;
    }

    private final Node<T> sentinel = new Node<>();

    /** Membuat daftar kosong. */
    public DoublyLinkedList() {
        clear();
    }

    @Override
    public void addFirst(T value) {
        linkBefore(sentinel.next, value);
    }

    @Override
    public void addLast(T value) {
        linkBefore(sentinel, value);
    }

    @Override
    protected void insertMiddle(int index, T value) {
        linkBefore(nodeAt(index), value);
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).value;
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
        return unlink(sentinel.next);
    }

    @Override
    public T removeLast() {
        checkNotEmpty();
        return unlink(sentinel.prev);
    }

    @Override
    protected T removeMiddle(int index) {
        return unlink(nodeAt(index));
    }

    @Override
    public void clear() {
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return walk(true);
    }

    /** Pandangan dari belakang ke depan, dipakai langsung di for-each. */
    public Iterable<T> backward() {
        return () -> walk(false);
    }

    private Iterator<T> walk(boolean forward) {
        return new Iterator<>() {
            private Node<T> cursor = forward ? sentinel.next : sentinel.prev;

            @Override
            public boolean hasNext() {
                return cursor != sentinel;
            }

            @Override
            public T next() {
                if (cursor == sentinel) {
                    throw new NoSuchElementException();
                }
                T value = cursor.value;
                cursor = forward ? cursor.next : cursor.prev;
                return value;
            }
        };
    }

    private void linkBefore(Node<T> right, T value) {
        Node<T> node = new Node<>();
        node.value = value;
        node.prev = right.prev;
        node.next = right;
        right.prev.next = node;
        right.prev = node;
        size++;
    }

    private T unlink(Node<T> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        return node.value;
    }

    /** Mencari dari ujung yang lebih dekat, paling banyak n/2 langkah. */
    private Node<T> nodeAt(int index) {
        Node<T> node = sentinel;
        if (index < size / 2) {
            for (int i = 0; i <= index; i++) {
                node = node.next;
            }
        } else {
            for (int i = size; i > index; i--) {
                node = node.prev;
            }
        }
        return node;
    }
}
