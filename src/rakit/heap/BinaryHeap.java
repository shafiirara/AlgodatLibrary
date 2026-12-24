package rakit.heap;

import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Binary heap: pohon biner lengkap yang disimpan di array.
 *
 * <p>Untuk node di indeks i, induknya di (i-1)/2 dan anaknya di 2i+1 dan 2i+2.
 * Invarian: induk tidak pernah lebih besar daripada anaknya menurut comparator.
 * Pakai Comparator.naturalOrder() untuk min-heap dan Comparator.reverseOrder()
 * untuk max-heap.
 */
public final class BinaryHeap<T> {

    private final Comparator<? super T> order;
    private Object[] items;
    private int size;

    /** Membuat heap kosong. */
    public BinaryHeap(Comparator<? super T> order) {
        this.order = Objects.requireNonNull(order);
        this.items = new Object[8];
    }

    /** Membangun heap dari isi array dalam O(n). Array asal tidak diubah. */
    public BinaryHeap(T[] source, Comparator<? super T> order) {
        this.order = Objects.requireNonNull(order);
        this.size = source.length;
        this.items = Arrays.copyOf(source, Math.max(8, size), Object[].class);
        for (int i = size / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    /** Menambah elemen, O(log n). */
    public void insert(T value) {
        Objects.requireNonNull(value, "heap tidak menerima null");
        if (size == items.length) {
            items = Arrays.copyOf(items, size * 2);
        }
        items[size] = value;
        siftUp(size);
        size++;
    }

    /**
     * Melihat elemen akar, O(1).
     *
     * @throws NoSuchElementException jika kosong
     */
    public T top() {
        if (size == 0) {
            throw new NoSuchElementException("heap kosong");
        }
        return item(0);
    }

    /**
     * Mengambil elemen akar, O(log n).
     *
     * @throws NoSuchElementException jika kosong
     */
    public T extractTop() {
        T top = top();
        size--;
        items[0] = items[size];
        items[size] = null;
        siftDown(0);
        return top;
    }

    /** Banyaknya elemen. */
    public int size() {
        return size;
    }

    /** Mengembalikan true jika tidak ada elemen. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Isi heap sesuai urutan level (urutan array). */
    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(items, size));
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (order.compare(item(parent), item(index)) <= 0) {
                return;
            }
            swap(parent, index);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (2 * index + 1 < size) {
            int child = 2 * index + 1;
            if (child + 1 < size && order.compare(item(child + 1), item(child)) < 0) {
                child++; // pilih anak yang lebih kecil
            }
            if (order.compare(item(index), item(child)) <= 0) {
                return;
            }
            swap(index, child);
            index = child;
        }
    }

    private void swap(int a, int b) {
        Object temporary = items[a];
        items[a] = items[b];
        items[b] = temporary;
    }

    @SuppressWarnings("unchecked") // array hanya diisi elemen bertipe T
    private T item(int index) {
        return (T) items[index];
    }
}
