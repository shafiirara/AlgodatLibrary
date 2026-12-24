package rakit.bench;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import rakit.list.DoublyLinkedList;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;
import rakit.sort.BubbleSort;
import rakit.sort.HeapSort;
import rakit.sort.InsertionSort;
import rakit.sort.MergeSort;
import rakit.sort.QuickSort;
import rakit.sort.SelectionSort;
import rakit.sort.Sorter;
import rakit.tree.BinarySearchTree;

public final class Benchmark {

    private static long comparisons;

    private Benchmark() {
    }

    public static void main(String[] args) {
        Sorter[] sorters = {new BubbleSort(), new SelectionSort(), new InsertionSort(),
            new MergeSort(), new QuickSort(), new HeapSort()};

        System.out.println("Jumlah perbandingan");
        System.out.printf("%-15s %12s %12s %12s %12s%n", "algoritma",
                "acak 1000", "acak 10000", "urut 10000", "balik 10000");
        for (Sorter sorter : sorters) {
            System.out.printf("%-15s %12d %12d %12d %12d%n", sorter.getClass().getSimpleName(),
                    count(sorter, random(1000)), count(sorter, random(10_000)),
                    count(sorter, ascending(10_000)), count(sorter, descending(10_000)));
        }

        System.out.println("\nWaktu median 7 kali, data acak (ms)");
        System.out.printf("%-15s %12s %12s%n", "algoritma", "1000", "10000");
        for (Sorter sorter : sorters) {
            for (int i = 0; i < 5; i++) { // pemanasan supaya JVM selesai mengoptimalkan kode
                time(sorter, 1000);
                time(sorter, 10_000);
            }
            System.out.printf("%-15s %12.2f %12.2f%n", sorter.getClass().getSimpleName(),
                    time(sorter, 1000), time(sorter, 10_000));
        }

        System.out.println("\nTinggi BST, 10000 nilai");
        System.out.println("acak    : " + height(shuffled(10_000)));
        System.out.println("terurut : " + height(ascending(10_000)));

        System.out.println("\nremoveLast sampai habis, 20000 elemen (ms)");
        drain(new SinglyLinkedList<>()); // pemanasan JVM
        drain(new DoublyLinkedList<>());
        System.out.printf("singly  : %.2f%n", drain(new SinglyLinkedList<>()));
        System.out.printf("doubly  : %.2f%n", drain(new DoublyLinkedList<>()));
    }

    private static long count(Sorter sorter, Integer[] data) {
        comparisons = 0;
        sorter.sort(data, (a, b) -> {
            comparisons++;
            return a.compareTo(b);
        });
        return comparisons;
    }

    private static double time(Sorter sorter, int n) {
        double[] results = new double[7];
        for (int i = 0; i < results.length; i++) {
            Integer[] data = random(n);
            long start = System.nanoTime();
            sorter.sort(data);
            results[i] = (System.nanoTime() - start) / 1e6;
        }
        Arrays.sort(results);
        return results[3];
    }

    private static int height(Integer[] values) {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>(Comparator.naturalOrder());
        for (Integer value : values) {
            tree.insert(value);
        }
        return tree.height();
    }

    private static double drain(LinearList<Integer> list) {
        for (int i = 0; i < 20_000; i++) {
            list.addLast(i);
        }
        long start = System.nanoTime();
        while (!list.isEmpty()) {
            list.removeLast();
        }
        return (System.nanoTime() - start) / 1e6;
    }

    private static Integer[] random(int n) {
        Random random = new Random(2026);
        Integer[] data = new Integer[n];
        Arrays.setAll(data, i -> random.nextInt(1_000_000));
        return data;
    }

    private static Integer[] shuffled(int n) {
        Integer[] data = ascending(n);
        Random random = new Random(2026);
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Integer temporary = data[i];
            data[i] = data[j];
            data[j] = temporary;
        }
        return data;
    }

    private static Integer[] ascending(int n) {
        Integer[] data = new Integer[n];
        Arrays.setAll(data, i -> i);
        return data;
    }

    private static Integer[] descending(int n) {
        Integer[] data = new Integer[n];
        Arrays.setAll(data, i -> n - i);
        return data;
    }
}
