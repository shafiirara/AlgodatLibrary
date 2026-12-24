package rakit.demo;

import java.util.Arrays;
import java.util.Comparator;
import rakit.graph.Graph;
import rakit.graph.ShortestPath;
import rakit.graph.SpanningTree;
import rakit.graph.Traversal;
import rakit.list.CircularLinkedList;
import rakit.list.DoublyLinkedList;
import rakit.list.SinglyLinkedList;
import rakit.queue.ArrayQueue;
import rakit.queue.PriorityQueue;
import rakit.queue.Queue;
import rakit.sort.BubbleSort;
import rakit.sort.HeapSort;
import rakit.sort.InsertionSort;
import rakit.sort.MergeSort;
import rakit.sort.QuickSort;
import rakit.sort.SelectionSort;
import rakit.sort.Sorter;
import rakit.stack.Expression;
import rakit.stack.LinkedStack;
import rakit.stack.Stack;
import rakit.tree.BinarySearchTree;

/**
 * Contoh pemakaian library dengan kasus sehari-hari.
 * Tanpa argumen semua topik dijalankan; dengan argumen hanya topik itu:
 * list, stack, queue, sort, tree, atau graph.
 */
public final class Demo {

    private record PrintJob(String file, int pages) {
    }

    private record Student(String name, int score) {
        @Override
        public String toString() {
            return name + "=" + score;
        }
    }

    private Demo() {
    }

    public static void main(String[] args) {
        String[] topics = args.length > 0
                ? args : new String[] {"list", "stack", "queue", "sort", "tree", "graph"};
        for (String topic : topics) {
            System.out.println("===== " + topic.toUpperCase() + " =====");
            switch (topic) {
                case "list" -> list();
                case "stack" -> stack();
                case "queue" -> queue();
                case "sort" -> sort();
                case "tree" -> tree();
                case "graph" -> graph();
                default -> {
                    System.err.println("Pilihan: list, stack, queue, sort, tree, graph");
                    System.exit(2);
                }
            }
            System.out.println();
        }
    }

    private static void list() {
        SinglyLinkedList<String> tasks = new SinglyLinkedList<>();
        tasks.addLast("kuis");
        tasks.addLast("laporan");
        tasks.insert(1, "praktikum");
        System.out.println("Daftar tugas        : " + tasks);
        tasks.reverse();
        System.out.println("Setelah dibalik     : " + tasks);

        DoublyLinkedList<String> history = new DoublyLinkedList<>();
        history.addLast("beranda");
        history.addLast("materi");
        history.addLast("nilai");
        System.out.print("Riwayat halaman     :");
        for (String page : history.backward()) {
            System.out.print(" " + page);
        }
        System.out.println(" (terbaru dulu)");

        CircularLinkedList<String> duty = new CircularLinkedList<>();
        duty.addLast("Ayu");
        duty.addLast("Bima");
        duty.addLast("Citra");
        System.out.print("Giliran piket       :");
        for (int day = 1; day <= 5; day++) {
            System.out.print(" hari" + day + "=" + duty.get(0));
            duty.rotate();
        }
        System.out.println();
    }

    private static void stack() {
        Stack<String> undo = new LinkedStack<>();
        undo.push("ketik judul");
        undo.push("tebalkan");
        undo.push("hapus paragraf");
        System.out.println("Undo                : " + undo.pop() + ", sisa " + undo);

        String expression = "(80 + 90) / 2 - 3 ^ 2";
        System.out.println("Infix               : " + expression);
        System.out.println("Postfix             : " + Expression.toPostfix(expression));
        System.out.println("Hasil               : " + Expression.evaluate(expression));
        try {
            Expression.evaluate("(80 + 90");
        } catch (IllegalArgumentException e) {
            System.out.println("\"(80 + 90\" ditolak   : " + e.getMessage());
        }
    }

    private static void queue() {
        Queue<PrintJob> arrival = new ArrayQueue<>();
        Queue<PrintJob> shortest = new PriorityQueue<>(Comparator.comparingInt(PrintJob::pages));
        PrintJob[] jobs = {
            new PrintJob("skripsi.pdf", 120), new PrintJob("ktp.jpg", 1), new PrintJob("tugas.docx", 8)};
        for (PrintJob job : jobs) {
            arrival.enqueue(job);
            shortest.enqueue(job);
        }
        System.out.print("Printer FIFO        :");
        while (!arrival.isEmpty()) {
            System.out.print(" " + arrival.dequeue().file());
        }
        System.out.print("\nPrinter prioritas   :");
        while (!shortest.isEmpty()) {
            System.out.print(" " + shortest.dequeue().file());
        }
        System.out.println(" (halaman paling sedikit dulu)");
    }

    private static void sort() {
        Integer[] numbers = {42, 7, 19, 3, 88, 7, 25};
        System.out.println("Data awal           : " + Arrays.toString(numbers));
        Sorter[] sorters = {new BubbleSort(), new SelectionSort(), new InsertionSort(),
            new MergeSort(), new QuickSort(), new HeapSort()};
        for (Sorter sorter : sorters) {
            Integer[] copy = numbers.clone();
            sorter.sort(copy);
            System.out.printf("%-20s: %s%n", sorter.getClass().getSimpleName(), Arrays.toString(copy));
        }
        Student[] students = {
            new Student("Dewi", 85), new Student("Eko", 92), new Student("Fitri", 85)};
        new MergeSort().sort(students, Comparator.comparingInt(Student::score).reversed());
        System.out.println("Peringkat nilai     : " + Arrays.toString(students));
    }

    private static void tree() {
        BinarySearchTree<Integer> books = new BinarySearchTree<>(Comparator.naturalOrder());
        for (int code : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            books.insert(code);
        }
        System.out.println("Kode buku in-order  : " + books.inOrder());
        System.out.println("Pre-order           : " + books.preOrder());
        System.out.println("Post-order          : " + books.postOrder());
        System.out.println("Level-order         : " + books.levelOrder());
        System.out.println("Min, max, tinggi    : " + books.min() + ", " + books.max() + ", " + books.height());
        books.remove(50);
        System.out.println("Setelah hapus akar  : " + books.levelOrder());
    }

    private static void graph() {
        // Jarak hanya angka contoh, bukan jarak sebenarnya.
        Graph<String> campus = Graph.undirected();
        campus.addEdge("Gerbang", "Perpustakaan", 4);
        campus.addEdge("Gerbang", "Kantin", 2);
        campus.addEdge("Kantin", "Perpustakaan", 1);
        campus.addEdge("Perpustakaan", "Lab", 5);
        campus.addEdge("Kantin", "Lab", 8);
        campus.addEdge("Lab", "Aula", 3);
        System.out.println("BFS dari Gerbang    : " + Traversal.bfs(campus, "Gerbang"));
        System.out.println("DFS dari Gerbang    : " + Traversal.dfs(campus, "Gerbang"));
        ShortestPath<String> path = new ShortestPath<>(campus, "Gerbang");
        System.out.println("Rute ke Aula        : " + path.pathTo("Aula") + ", jarak " + path.distanceTo("Aula"));
        System.out.println("MST Kruskal         : " + SpanningTree.kruskal(campus).edges());
        System.out.println("Bobot Kruskal, Prim : " + SpanningTree.kruskal(campus).totalWeight()
                + ", " + SpanningTree.prim(campus).totalWeight());

        Graph<String> courses = Graph.directed();
        courses.addEdge("Dasar Pemrograman", "Struktur Data");
        courses.addEdge("Struktur Data", "Kecerdasan Buatan");
        courses.addEdge("Matematika Diskrit", "Struktur Data");
        System.out.println("Urutan mata kuliah  : " + Traversal.topologicalOrder(courses));
        System.out.println("Ada siklus?         : " + Traversal.hasCycle(courses));
    }
}
