package rakit.list;

import java.util.Iterator;
import java.util.NoSuchElementException;

/** Linked list satu arah: setiap node hanya mengenal node sesudahnya. */
public class SinglyLinkedList<T> implements Iterable<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Menambah di depan, O(1). */
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    /** Menambah di belakang, O(1) karena tail disimpan. */
    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    /** Menyisipkan di posisi index, O(n). */
    public void insert(int index, T value) {
        if (index == size) {
            addLast(value);
            return;
        }
        checkIndex(index);
        if (index == 0) {
            addFirst(value);
            return;
        }
        Node<T> before = nodeAt(index - 1);
        Node<T> node = new Node<>(value);
        node.next = before.next;
        before.next = node;
        size++;
    }

    /** Mengambil nilai di posisi index, O(n). */
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).value;
    }

    /** Menghapus dan mengembalikan elemen pertama, O(1). */
    public T removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("list kosong");
        }
        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    /** Menghapus dan mengembalikan elemen di posisi index, O(n). */
    public T remove(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        Node<T> before = nodeAt(index - 1);
        T value = before.next.value;
        before.next = before.next.next;
        if (before.next == null) {
            tail = before;
        }
        size--;
        return value;
    }

    /** Posisi pertama sebuah nilai, atau -1 jika tidak ada, O(n). */
    public int indexOf(T value) {
        int index = 0;
        for (T item : this) {
            if (item.equals(value)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /** Membalik urutan list, O(n). */
    public void reverse() {
        Node<T> previous = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Membuat list bisa dipakai di for-each. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        String text = "";
        for (T item : this) {
            text += (text.isEmpty() ? "" : " -> ") + item;
        }
        return "[" + text + "]";
    }

    private Node<T> nodeAt(int index) {
        Node<T> node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + size);
        }
    }
}
