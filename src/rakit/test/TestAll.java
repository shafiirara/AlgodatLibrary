package rakit.test;

import java.util.Arrays;
import java.util.Random;
import rakit.graph.Graph;
import rakit.list.SinglyLinkedList;
import rakit.queue.LinkedQueue;
import rakit.queue.Queue;
import rakit.sort.Sorting;
import rakit.stack.LinkedStack;
import rakit.stack.Stack;
import rakit.tree.BinarySearchTree;

/** Pengujian sederhana: hasil library dibandingkan dengan hasil yang diharapkan. */
public class TestAll {

    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        listTest();
        stackTest();
        queueTest();
        sortTest();
        treeTest();
        graphTest();
        System.out.println("Hasil: " + passed + " lulus, " + failed + " gagal");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, Object expected, Object actual) {
        if (expected.toString().equals(actual.toString())) {
            passed++;
        } else {
            failed++;
            System.out.println("GAGAL " + name + ": harapan " + expected + ", hasil " + actual);
        }
    }

    /** Memastikan sebuah aksi memang ditolak dengan exception. */
    private static void checkError(String name, Runnable action) {
        String result = "tidak ada exception";
        try {
            action.run();
        } catch (RuntimeException e) {
            result = "exception";
        }
        check(name, "exception", result);
    }

    private static void listTest() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        checkError("list: hapus saat kosong", list::removeFirst);
        list.reverse();
        check("list: balik saat kosong", "[]", list);
        list.addLast(2);
        list.addFirst(1);
        list.addLast(4);
        list.insert(2, 3);
        check("list: tambah dan sisip", "[1 -> 2 -> 3 -> 4]", list);
        list.insert(4, 5);
        list.insert(0, 0);
        check("list: sisip di ujung", "[0 -> 1 -> 2 -> 3 -> 4 -> 5]", list);
        check("list: get", 3, list.get(3));
        check("list: indexOf", 4, list.indexOf(4));
        check("list: indexOf tidak ada", -1, list.indexOf(99));
        check("list: hapus tengah", 2, list.remove(2));
        check("list: hapus terakhir", 5, list.remove(4));
        list.addLast(9);
        check("list: tail benar setelah hapus", "[0 -> 1 -> 3 -> 4 -> 9]", list);
        list.reverse();
        list.addLast(7);
        check("list: tail benar setelah dibalik", "[9 -> 4 -> 3 -> 1 -> 0 -> 7]", list);
        check("list: size", 6, list.size());
        checkError("list: index terlalu besar", () -> list.get(6));
        checkError("list: index negatif", () -> list.insert(-1, 0));
        while (!list.isEmpty()) {
            list.removeFirst();
        }
        list.addLast(1);
        check("list: dipakai lagi setelah kosong", "[1]", list);
    }

    private static void stackTest() {
        Stack<String> stack = new LinkedStack<>();
        checkError("stack: pop saat kosong", stack::pop);
        checkError("stack: peek saat kosong", stack::peek);
        stack.push("a");
        stack.push("b");
        stack.push("c");
        check("stack: peek", "c", stack.peek());
        check("stack: peek tidak menghapus", 3, stack.size());
        check("stack: LIFO", "cba", stack.pop() + stack.pop() + stack.pop());
        check("stack: kosong lagi", true, stack.isEmpty());
    }

    private static void queueTest() {
        Queue<String> queue = new LinkedQueue<>();
        checkError("queue: dequeue saat kosong", queue::dequeue);
        checkError("queue: peek saat kosong", queue::peek);
        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");
        check("queue: peek", "a", queue.peek());
        check("queue: peek tidak menghapus", 3, queue.size());
        check("queue: FIFO", "abc", queue.dequeue() + queue.dequeue() + queue.dequeue());
        check("queue: kosong lagi", true, queue.isEmpty());
    }

    private static void sortTest() {
        sortCase("kosong", new int[] {});
        sortCase("satu angka", new int[] {5});
        sortCase("sudah urut", new int[] {1, 2, 3, 4, 5});
        sortCase("terbalik", new int[] {5, 4, 3, 2, 1});
        sortCase("kembar dan negatif", new int[] {3, -1, 3, 0, -1, 3});
        sortCase("semua sama", new int[] {7, 7, 7, 7});
        sortCase("1000 angka acak", new Random(1).ints(1000, -500, 500).toArray());
    }

    private static void sortCase(String name, int[] data) {
        int[] sorted = data.clone();
        Arrays.sort(sorted); // pembanding dari Java
        String expected = Arrays.toString(sorted);
        int[] copy = data.clone();
        Sorting.bubble(copy);
        check("bubble: " + name, expected, Arrays.toString(copy));
        copy = data.clone();
        Sorting.selection(copy);
        check("selection: " + name, expected, Arrays.toString(copy));
        copy = data.clone();
        Sorting.insertion(copy);
        check("insertion: " + name, expected, Arrays.toString(copy));
        copy = data.clone();
        Sorting.merge(copy);
        check("merge: " + name, expected, Arrays.toString(copy));
        copy = data.clone();
        Sorting.quick(copy);
        check("quick: " + name, expected, Arrays.toString(copy));
    }

    private static void treeTest() {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        checkError("tree: min saat kosong", tree::min);
        check("tree: tinggi saat kosong", 0, tree.height());
        for (int value : new int[] {50, 30, 70, 20, 40, 60, 80, 65}) {
            tree.insert(value);
        }
        tree.insert(40);
        check("tree: nilai kembar diabaikan", 8, tree.size());
        check("tree: in-order", "[20 -> 30 -> 40 -> 50 -> 60 -> 65 -> 70 -> 80]", tree.inOrder());
        check("tree: pre-order", "[50 -> 30 -> 20 -> 40 -> 70 -> 60 -> 65 -> 80]", tree.preOrder());
        check("tree: post-order", "[20 -> 40 -> 30 -> 65 -> 60 -> 80 -> 70 -> 50]", tree.postOrder());
        check("tree: level-order", "[50 -> 30 -> 70 -> 20 -> 40 -> 60 -> 80 -> 65]", tree.levelOrder());
        check("tree: min", 20, tree.min());
        check("tree: tinggi", 4, tree.height());
        check("tree: contains", "true false", tree.contains(65) + " " + tree.contains(99));
        tree.remove(99);
        check("tree: hapus nilai yang tidak ada", 8, tree.size());
        tree.remove(20);
        check("tree: hapus daun", "[50 -> 30 -> 70 -> 40 -> 60 -> 80 -> 65]", tree.levelOrder());
        tree.remove(60);
        check("tree: hapus satu anak", "[50 -> 30 -> 70 -> 40 -> 65 -> 80]", tree.levelOrder());
        tree.remove(50);
        check("tree: hapus dua anak", "[65 -> 30 -> 70 -> 40 -> 80]", tree.levelOrder());
        check("tree: size setelah hapus", 5, tree.size());
    }

    private static void graphTest() {
        Graph graph = new Graph("A", "B", "C", "D", "E");
        graph.connect("A", "B", 4);
        graph.connect("A", "C", 1);
        graph.connect("C", "B", 2);
        graph.connect("B", "D", 5);
        check("graph: BFS", "[A -> B -> C -> D]", graph.bfs("A"));
        check("graph: DFS", "[A -> B -> C -> D]", graph.dfs("A"));
        check("graph: DFS dari C", "[C -> A -> B -> D]", graph.dfs("C"));
        check("graph: BFS dari C", "[C -> A -> B -> D]", graph.bfs("C"));
        check("graph: jalur memutar lebih pendek", "[A -> C -> B -> D]", graph.shortestPath("A", "D"));
        check("graph: jarak", 8, graph.pathLength(graph.shortestPath("A", "D")));
        check("graph: ke diri sendiri", "[A]", graph.shortestPath("A", "A"));
        check("graph: tidak terjangkau", "[]", graph.shortestPath("A", "E"));
        checkError("graph: MST saat terputus", graph::minimumSpanningTree);
        graph.connect("D", "E", 3);
        check("graph: MST", "A-C(1) B-C(2) B-D(5) D-E(3)", graph.minimumSpanningTree());
        check("graph: total MST", 11, graph.minimumSpanningTree().totalWeight());
        checkError("graph: simpul tidak dikenal", () -> graph.bfs("Z"));
        checkError("graph: bobot negatif", () -> graph.connect("A", "B", -1));
        checkError("graph: ke diri sendiri", () -> graph.connect("A", "A", 1));

        Graph square = new Graph("A", "B", "C", "D");
        square.connect("A", "B", 1);
        square.connect("A", "C", 1);
        square.connect("B", "D", 1);
        check("graph: BFS melebar", "[A -> B -> C -> D]", square.bfs("A"));
        check("graph: DFS mendalam", "[A -> B -> D -> C]", square.dfs("A"));
    }
}
