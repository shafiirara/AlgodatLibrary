package rakit.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import rakit.sort.BubbleSort;
import rakit.sort.HeapSort;
import rakit.sort.InsertionSort;
import rakit.sort.MergeSort;
import rakit.sort.QuickSort;
import rakit.sort.SelectionSort;
import rakit.sort.Sorter;

final class SortTest {

    private record Student(String name, int score) {
    }

    private SortTest() {
    }

    static void run() {
        all("bubble", new BubbleSort());
        all("selection", new SelectionSort());
        all("insertion", new InsertionSort());
        all("merge", new MergeSort());
        all("quick", new QuickSort());
        all("heap", new HeapSort());
        stable("bubble", new BubbleSort());
        stable("insertion", new InsertionSort());
        stable("merge", new MergeSort());

        Integer[] large = new Integer[200_000];
        Arrays.fill(large, 1);
        new QuickSort().sort(large);
        Check.isTrue("quick 200000 nilai kembar tanpa stack overflow",
                Sorter.isSorted(large, Comparator.naturalOrder()));
        for (int step : new int[] {1, -1}) {
            long[] comparisons = new long[1];
            Integer[] ordered = new Integer[100_000];
            Arrays.setAll(ordered, i -> i * step);
            new QuickSort().sort(ordered, (a, b) -> {
                comparisons[0]++;
                return a.compareTo(b);
            });
            Check.isTrue("quick tetap O(n log n) pada data terurut/terbalik",
                    comparisons[0] < 4_000_000);
        }
        Check.isTrue("isSorted mendeteksi data acak",
                !Sorter.isSorted(new Integer[] {2, 1}, Comparator.naturalOrder()));
    }

    private static void all(String name, Sorter sorter) {
        matches(name + " kosong", sorter, new Integer[] {});
        matches(name + " satu elemen", sorter, new Integer[] {5});
        matches(name + " sudah terurut", sorter, new Integer[] {1, 2, 3, 4, 5});
        matches(name + " terbalik", sorter, new Integer[] {5, 4, 3, 2, 1});
        matches(name + " kembar dan negatif", sorter, new Integer[] {3, -1, 3, 0, -1, 3});

        Random random = new Random(17);
        for (int round = 0; round < 50; round++) {
            Integer[] data = new Integer[random.nextInt(300)];
            Arrays.setAll(data, i -> random.nextInt(200) - 100);
            matches(name + " acak ke-" + round, sorter, data);
        }

        String[] words = {"mangga", "apel", "jeruk"};
        sorter.sort(words, Comparator.reverseOrder());
        Check.equal(name + " menurun", "[mangga, jeruk, apel]", Arrays.toString(words));
    }

    private static void matches(String name, Sorter sorter, Integer[] data) {
        Integer[] expected = data.clone();
        Arrays.sort(expected);
        sorter.sort(data);
        Check.isTrue(name, Arrays.equals(expected, data));
    }

    /** Stabil berarti nilai yang sama tetap dalam urutan aslinya. */
    private static void stable(String name, Sorter sorter) {
        Random random = new Random(19);
        Student[] data = new Student[500];
        Arrays.setAll(data, i -> new Student("m" + i, random.nextInt(10)));
        Student[] expected = data.clone();
        Comparator<Student> byScore = Comparator.comparingInt(Student::score);
        Arrays.sort(expected, byScore); // Arrays.sort untuk objek dijamin stabil
        sorter.sort(data, byScore);
        Check.isTrue(name + " stabil", Arrays.equals(expected, data));
    }
}
