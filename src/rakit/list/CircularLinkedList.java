package rakit.list;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Linked list melingkar satu arah yang hanya menyimpan referensi {@code last}.
 *
 * <p>Invarian: jika tidak kosong, last.next adalah elemen pertama. Dengan satu
 * referensi saja, kedua ujung bisa dicapai dalam O(1).
 */
public final class CircularLinkedList<T> extends BaseList<T> {

    private static final class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> last;

    @Override
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        if (last == null) {
            node.next = node;
            last = node;
        } else {
            node.next = last.next;
            last.next = node;
        }
        size++;
    }

    @Override
    public void addLast(T value) {
        addFirst(value);
        last = last.next;
    }

    @Override
    protected void insertMiddle(int index, T value) {
        Node<T> before = nodeAt(index - 1);
        Node<T> node = new Node<>(value);
        node.next = before.next;
        before.next = node;
        size++;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return index == size - 1 ? last.value : nodeAt(index).value;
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
        Node<T> first = last.next;
        if (size == 1) {
            last = null;
        } else {
            last.next = first.next;
        }
        size--;
        return first.value;
    }

    /** O(n): node sebelum last harus dicari dengan berkeliling. */
    @Override
    public T removeLast() {
        checkNotEmpty();
        if (size == 1) {
            return removeFirst();
        }
        T value = last.value;
        Node<T> before = nodeAt(size - 2);
        before.next = last.next;
        last = before;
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

    /** Memutar lingkaran satu langkah: elemen pertama pindah ke belakang, O(1). */
    public void rotate() {
        if (last != null) {
            last = last.next;
        }
    }

    @Override
    public void clear() {
        last = null;
        size = 0;
    }

    /** Berjalan tepat satu putaran, tidak berputar tanpa henti. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cursor = last;
            private int remaining = size;

            @Override
            public boolean hasNext() {
                return remaining > 0;
            }

            @Override
            public T next() {
                if (remaining == 0) {
                    throw new NoSuchElementException();
                }
                remaining--;
                cursor = cursor.next;
                return cursor.value;
            }
        };
    }

    private Node<T> nodeAt(int index) {
        Node<T> node = last.next;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }
}
