package rakit.demo;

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

/** Contoh pemakaian semua isi library. */
public class Demo {

    public static void main(String[] args) {
        listDemo();
        stackDemo();
        queueDemo();
        sortDemo();
        treeDemo();
        graphDemo();
    }

    private static void listDemo() {
        System.out.println("=== LINKED LIST ===");
        SinglyLinkedList<String> tasks = new SinglyLinkedList<>();
        tasks.addLast("kuis");
        tasks.addLast("laporan");
        tasks.insert(1, "praktikum");
        System.out.println("Daftar tugas   : " + tasks);
        System.out.println("Posisi laporan : " + tasks.indexOf("laporan"));
        tasks.remove(0);
        System.out.println("Hapus pertama  : " + tasks);
        tasks.reverse();
        System.out.println("Dibalik        : " + tasks);
    }

    private static void stackDemo() {
        System.out.println("\n=== STACK ===");
        Stack<String> history = new LinkedStack<>();
        history.push("Beranda");
        history.push("Materi");
        history.push("Nilai");
        System.out.println("Riwayat halaman: " + history);
        System.out.println("Tombol kembali : keluar dari " + history.pop() + ", ke " + history.peek());
        System.out.println("(a + b) * c    : " + (isBalanced("(a + b) * c") ? "kurung cocok" : "kurung salah"));
        System.out.println("((a + b) * c   : " + (isBalanced("((a + b) * c") ? "kurung cocok" : "kurung salah"));
    }

    /** Setiap kurung buka disimpan, lalu diambil saat bertemu kurung tutup. */
    private static boolean isBalanced(String text) {
        Stack<Character> open = new LinkedStack<>();
        for (char c : text.toCharArray()) {
            if (c == '(') {
                open.push(c);
            } else if (c == ')') {
                if (open.isEmpty()) {
                    return false;
                }
                open.pop();
            }
        }
        return open.isEmpty();
    }

    private static void queueDemo() {
        System.out.println("\n=== QUEUE ===");
        Queue<String> printer = new LinkedQueue<>();
        printer.enqueue("tugas.docx");
        printer.enqueue("ktp.jpg");
        printer.enqueue("skripsi.pdf");
        System.out.println("Antrean printer: " + printer);
        System.out.println("Dicetak        : " + printer.dequeue());
        System.out.println("Berikutnya     : " + printer.peek());
    }

    private static void sortDemo() {
        System.out.println("\n=== SORTING ===");
        int[] numbers = {42, 7, 19, 3, 88, 7, 25};
        System.out.println("Data awal      : " + Arrays.toString(numbers));
        Sorting.quick(numbers);
        System.out.println("Setelah diurut : " + Arrays.toString(numbers));

        System.out.println("Waktu untuk 20000 angka acak (bisa berbeda tiap komputer):");
        String[] names = {"bubble", "selection", "insertion", "merge", "quick"};
        for (String name : names) {
            int[] data = new Random(1).ints(20_000, 0, 1_000_000).toArray();
            long start = System.nanoTime();
            switch (name) {
                case "bubble": Sorting.bubble(data); break;
                case "selection": Sorting.selection(data); break;
                case "insertion": Sorting.insertion(data); break;
                case "merge": Sorting.merge(data); break;
                default: Sorting.quick(data);
            }
            System.out.printf("  %-12s : %.1f ms%n", name, (System.nanoTime() - start) / 1e6);
        }
    }

    private static void treeDemo() {
        System.out.println("\n=== TREE ===");
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int value : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            tree.insert(value);
        }
        System.out.println("In-order       : " + tree.inOrder());
        System.out.println("Pre-order      : " + tree.preOrder());
        System.out.println("Post-order     : " + tree.postOrder());
        System.out.println("Level-order    : " + tree.levelOrder());
        System.out.println("Ada 60? tinggi?: " + tree.contains(60) + ", " + tree.height());
        tree.remove(50);
        System.out.println("Hapus akar 50  : " + tree.levelOrder());
    }

    private static void graphDemo() {
        System.out.println("\n=== GRAPH ===");
        // Jarak hanya angka contoh.
        Graph campus = new Graph("Gerbang", "Kantin", "Perpus", "Lab", "Aula");
        campus.connect("Gerbang", "Perpus", 4);
        campus.connect("Gerbang", "Kantin", 2);
        campus.connect("Kantin", "Perpus", 1);
        campus.connect("Kantin", "Lab", 8);
        campus.connect("Perpus", "Lab", 5);
        campus.connect("Lab", "Aula", 3);
        System.out.println("BFS            : " + campus.bfs("Gerbang"));
        System.out.println("DFS            : " + campus.dfs("Gerbang"));
        SinglyLinkedList<String> path = campus.shortestPath("Gerbang", "Aula");
        System.out.println("Rute terpendek : " + path + ", jarak " + campus.pathLength(path));
        Graph tree = campus.minimumSpanningTree();
        System.out.println("MST            : " + tree + ", total " + tree.totalWeight());
    }
}
