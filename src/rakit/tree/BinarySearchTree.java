package rakit.tree;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;
import rakit.queue.LinkedQueue;
import rakit.queue.Queue;
import rakit.stack.LinkedStack;
import rakit.stack.Stack;

/**
 * Binary search tree tanpa nilai kembar.
 *
 * <p>Invarian: semua nilai di subpohon kiri lebih kecil dan semua nilai di
 * subpohon kanan lebih besar daripada nilai node. Seluruh operasi ditulis
 * iteratif agar pohon yang sangat miring tidak menyebabkan StackOverflowError.
 */
public final class BinarySearchTree<T> {

    private static final class Node<T> {
        T value;
        Node<T> left;
        Node<T> right;

        Node(T value) {
            this.value = value;
        }
    }

    private final Comparator<? super T> order;
    private Node<T> root;
    private int size;

    /** Membuat pohon kosong yang urutannya ditentukan {@code order}. */
    public BinarySearchTree(Comparator<? super T> order) {
        this.order = Objects.requireNonNull(order);
    }

    /** Menambah nilai. Mengembalikan false jika nilai sudah ada. */
    public boolean insert(T value) {
        Objects.requireNonNull(value, "pohon tidak menerima null");
        Node<T> parent = null;
        Node<T> current = root;
        int comparison = 0;
        while (current != null) {
            comparison = order.compare(value, current.value);
            if (comparison == 0) {
                return false;
            }
            parent = current;
            current = comparison < 0 ? current.left : current.right;
        }
        Node<T> node = new Node<>(value);
        if (parent == null) {
            root = node;
        } else if (comparison < 0) {
            parent.left = node;
        } else {
            parent.right = node;
        }
        size++;
        return true;
    }

    /** Mengembalikan true jika nilai ada di pohon. */
    public boolean contains(T value) {
        Node<T> current = root;
        while (current != null) {
            int comparison = order.compare(value, current.value);
            if (comparison == 0) {
                return true;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return false;
    }

    /** Menghapus nilai. Mengembalikan false jika nilai tidak ada. */
    public boolean remove(T value) {
        Node<T> parent = null;
        Node<T> target = root;
        while (target != null) {
            int comparison = order.compare(value, target.value);
            if (comparison == 0) {
                break;
            }
            parent = target;
            target = comparison < 0 ? target.left : target.right;
        }
        if (target == null) {
            return false;
        }

        if (target.left != null && target.right != null) {
            // Dua anak: salin nilai penerus (terkecil di kanan), lalu hapus penerusnya.
            parent = target;
            Node<T> successor = target.right;
            while (successor.left != null) {
                parent = successor;
                successor = successor.left;
            }
            target.value = successor.value;
            target = successor;
        }

        // Di titik ini target punya paling banyak satu anak.
        Node<T> child = target.left != null ? target.left : target.right;
        if (parent == null) {
            root = child;
        } else if (parent.left == target) {
            parent.left = child;
        } else {
            parent.right = child;
        }
        size--;
        return true;
    }

    /**
     * Nilai terkecil.
     *
     * @throws NoSuchElementException jika kosong
     */
    public T min() {
        checkNotEmpty();
        Node<T> node = root;
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    /**
     * Nilai terbesar.
     *
     * @throws NoSuchElementException jika kosong
     */
    public T max() {
        checkNotEmpty();
        Node<T> node = root;
        while (node.right != null) {
            node = node.right;
        }
        return node.value;
    }

    /** Kiri, node, kanan. Hasilnya selalu terurut naik. */
    public LinearList<T> inOrder() {
        LinearList<T> result = new SinglyLinkedList<>();
        Stack<Node<T>> pending = new LinkedStack<>();
        Node<T> node = root;
        while (node != null || !pending.isEmpty()) {
            while (node != null) {
                pending.push(node);
                node = node.left;
            }
            node = pending.pop();
            result.addLast(node.value);
            node = node.right;
        }
        return result;
    }

    /** Node, kiri, kanan. */
    public LinearList<T> preOrder() {
        LinearList<T> result = new SinglyLinkedList<>();
        Stack<Node<T>> pending = new LinkedStack<>();
        pushIfPresent(pending, root);
        while (!pending.isEmpty()) {
            Node<T> node = pending.pop();
            result.addLast(node.value);
            pushIfPresent(pending, node.right); // kanan dulu agar kiri keluar lebih dulu
            pushIfPresent(pending, node.left);
        }
        return result;
    }

    /** Kiri, kanan, node. Disusun sebagai kebalikan dari (node, kanan, kiri). */
    public LinearList<T> postOrder() {
        LinearList<T> result = new SinglyLinkedList<>();
        Stack<Node<T>> pending = new LinkedStack<>();
        pushIfPresent(pending, root);
        while (!pending.isEmpty()) {
            Node<T> node = pending.pop();
            result.addFirst(node.value);
            pushIfPresent(pending, node.left);
            pushIfPresent(pending, node.right);
        }
        return result;
    }

    /** Tingkat demi tingkat dari akar, kiri ke kanan. */
    public LinearList<T> levelOrder() {
        LinearList<T> result = new SinglyLinkedList<>();
        visitLevels(result);
        return result;
    }

    /** Banyaknya tingkat: 0 untuk pohon kosong, 1 jika hanya ada akar. */
    public int height() {
        return visitLevels(new SinglyLinkedList<>());
    }

    /** Banyaknya nilai. */
    public int size() {
        return size;
    }

    /** Mengembalikan true jika pohon kosong. */
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        return inOrder().toString();
    }

    private int visitLevels(LinearList<T> result) {
        Queue<Node<T>> waiting = new LinkedQueue<>();
        if (root != null) {
            waiting.enqueue(root);
        }
        int levels = 0;
        while (!waiting.isEmpty()) {
            levels++;
            for (int left = waiting.size(); left > 0; left--) {
                Node<T> node = waiting.dequeue();
                result.addLast(node.value);
                if (node.left != null) {
                    waiting.enqueue(node.left);
                }
                if (node.right != null) {
                    waiting.enqueue(node.right);
                }
            }
        }
        return levels;
    }

    private static <T> void pushIfPresent(Stack<Node<T>> stack, Node<T> node) {
        if (node != null) {
            stack.push(node);
        }
    }

    private void checkNotEmpty() {
        if (root == null) {
            throw new NoSuchElementException("pohon kosong");
        }
    }
}
