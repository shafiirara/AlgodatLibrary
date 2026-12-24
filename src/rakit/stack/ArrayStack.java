package rakit.stack;

import java.util.Arrays;
import java.util.NoSuchElementException;

/** Stack di atas array yang kapasitasnya digandakan saat penuh. */
public final class ArrayStack<T> implements Stack<T> {

    private Object[] items = new Object[8];
    private int size;

    @Override
    public void push(T value) {
        if (size == items.length) {
            items = Arrays.copyOf(items, size * 2);
        }
        items[size++] = value;
    }

    @Override
    public T pop() {
        T value = peek();
        items[--size] = null;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked") // array hanya diisi lewat push(T)
    public T peek() {
        if (size == 0) {
            throw new NoSuchElementException("stack kosong");
        }
        return (T) items[size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    /** Ditulis dari puncak ke dasar. */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (int i = size - 1; i >= 0; i--) {
            text.append(items[i]).append(i > 0 ? ", " : "");
        }
        return text.append(']').toString();
    }
}
