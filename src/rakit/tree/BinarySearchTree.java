package rakit.tree;

import java.util.NoSuchElementException;
import rakit.list.SinglyLinkedList;
import rakit.queue.LinkedQueue;
import rakit.queue.Queue;

/** Binary search tree: nilai lebih kecil di kiri, lebih besar di kanan, tanpa kembar. */
public class BinarySearchTree<T extends Comparable<T>> {

    private static class Node<T> {
        T value;
        Node<T> left;
        Node<T> right;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> root;
    private int size;

    /** Menambah nilai. Nilai yang sudah ada diabaikan. */
    public void insert(T value) {
        root = insert(root, value);
    }

    private Node<T> insert(Node<T> node, T value) {
        if (node == null) {
            size++;
            return new Node<>(value);
        }
        int comparison = value.compareTo(node.value);
        if (comparison < 0) {
            node.left = insert(node.left, value);
        } else if (comparison > 0) {
            node.right = insert(node.right, value);
        }
        return node;
    }

    /** Mencari nilai: tiap langkah hanya memilih kiri atau kanan. */
    public boolean contains(T value) {
        Node<T> node = root;
        while (node != null) {
            int comparison = value.compareTo(node.value);
            if (comparison == 0) {
                return true;
            }
            node = comparison < 0 ? node.left : node.right;
        }
        return false;
    }

    /** Menghapus nilai. Tidak terjadi apa-apa jika nilainya tidak ada. */
    public void remove(T value) {
        if (contains(value)) {
            root = remove(root, value);
            size--;
        }
    }

    private Node<T> remove(Node<T> node, T value) {
        int comparison = value.compareTo(node.value);
        if (comparison < 0) {
            node.left = remove(node.left, value);
        } else if (comparison > 0) {
            node.right = remove(node.right, value);
        } else if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        } else {
            // Dua anak: ganti dengan nilai terkecil di subpohon kanan.
            node.value = smallest(node.right);
            node.right = remove(node.right, node.value);
        }
        return node;
    }

    /** Nilai terkecil: terus ke kiri sampai habis. */
    public T min() {
        if (root == null) {
            throw new NoSuchElementException("tree kosong");
        }
        return smallest(root);
    }

    private T smallest(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    /** Kiri, akar, kanan. Hasilnya selalu terurut. */
    public SinglyLinkedList<T> inOrder() {
        SinglyLinkedList<T> result = new SinglyLinkedList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(Node<T> node, SinglyLinkedList<T> result) {
        if (node != null) {
            inOrder(node.left, result);
            result.addLast(node.value);
            inOrder(node.right, result);
        }
    }

    /** Akar, kiri, kanan. */
    public SinglyLinkedList<T> preOrder() {
        SinglyLinkedList<T> result = new SinglyLinkedList<>();
        preOrder(root, result);
        return result;
    }

    private void preOrder(Node<T> node, SinglyLinkedList<T> result) {
        if (node != null) {
            result.addLast(node.value);
            preOrder(node.left, result);
            preOrder(node.right, result);
        }
    }

    /** Kiri, kanan, akar. */
    public SinglyLinkedList<T> postOrder() {
        SinglyLinkedList<T> result = new SinglyLinkedList<>();
        postOrder(root, result);
        return result;
    }

    private void postOrder(Node<T> node, SinglyLinkedList<T> result) {
        if (node != null) {
            postOrder(node.left, result);
            postOrder(node.right, result);
            result.addLast(node.value);
        }
    }

    /** Tingkat demi tingkat dari atas, memakai queue. */
    public SinglyLinkedList<T> levelOrder() {
        SinglyLinkedList<T> result = new SinglyLinkedList<>();
        Queue<Node<T>> waiting = new LinkedQueue<>();
        if (root != null) {
            waiting.enqueue(root);
        }
        while (!waiting.isEmpty()) {
            Node<T> node = waiting.dequeue();
            result.addLast(node.value);
            if (node.left != null) {
                waiting.enqueue(node.left);
            }
            if (node.right != null) {
                waiting.enqueue(node.right);
            }
        }
        return result;
    }

    /** Banyak tingkat. Tree kosong tingginya 0. */
    public int height() {
        return height(root);
    }

    private int height(Node<T> node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
