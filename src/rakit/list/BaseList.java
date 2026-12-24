package rakit.list;

import java.util.NoSuchElementException;

/**
 * Bagian yang sama untuk semua linked list: pencatatan ukuran, pemeriksaan
 * indeks, dan pengalihan kasus ujung ke operasi addFirst/addLast/removeFirst/
 * removeLast. Subkelas cukup mengurus kasus "di tengah".
 */
abstract class BaseList<T> implements LinearList<T> {

    protected int size;

    /** Dipanggil hanya jika index berada di antara posisi pertama dan ukuran. */
    protected abstract void insertMiddle(int index, T value);

    /** Dipanggil hanya jika index bukan posisi pertama dan bukan posisi terakhir. */
    protected abstract T removeMiddle(int index);

    @Override
    public final void insert(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index " + index + ", ukuran " + size);
        }
        if (index == 0) {
            addFirst(value);
        } else if (index == size) {
            addLast(value);
        } else {
            insertMiddle(index, value);
        }
    }

    @Override
    public final T removeAt(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        return removeMiddle(index);
    }

    @Override
    public final int size() {
        return size;
    }

    protected final void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index " + index + ", ukuran " + size);
        }
    }

    protected final void checkNotEmpty() {
        if (size == 0) {
            throw new NoSuchElementException("daftar kosong");
        }
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        String separator = "";
        for (T item : this) {
            text.append(separator).append(item);
            separator = ", ";
        }
        return text.append(']').toString();
    }
}
