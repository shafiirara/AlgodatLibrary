package rakit.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.TreeSet;
import rakit.heap.BinaryHeap;
import rakit.tree.BinarySearchTree;

final class TreeTest {

    private TreeTest() {
    }

    static void run() {
        searchTree();
        removal();
        againstTreeSet();
        skewed();
        heap();
    }

    private static BinarySearchTree<Integer> treeOf(int... values) {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>(Comparator.naturalOrder());
        for (int value : values) {
            tree.insert(value);
        }
        return tree;
    }

    private static void searchTree() {
        BinarySearchTree<Integer> empty = treeOf();
        Check.raises("min pohon kosong", NoSuchElementException.class, empty::min);
        Check.raises("max pohon kosong", NoSuchElementException.class, empty::max);
        Check.equal("tinggi pohon kosong", 0, empty.height());
        Check.isTrue("hapus dari pohon kosong", !empty.remove(1));
        Check.equal("traversal kosong", "[]", empty.postOrder().toString());

        BinarySearchTree<Integer> tree = treeOf(50, 30, 70, 20, 40, 60, 80);
        Check.equal("inOrder", "[20, 30, 40, 50, 60, 70, 80]", tree.inOrder().toString());
        Check.equal("preOrder", "[50, 30, 20, 40, 70, 60, 80]", tree.preOrder().toString());
        Check.equal("postOrder", "[20, 40, 30, 60, 80, 70, 50]", tree.postOrder().toString());
        Check.equal("levelOrder", "[50, 30, 70, 20, 40, 60, 80]", tree.levelOrder().toString());
        Check.equal("tinggi", 3, tree.height());
        Check.equal("min", 20, tree.min());
        Check.equal("max", 80, tree.max());
        Check.isTrue("nilai kembar ditolak", !tree.insert(40));
        Check.equal("ukuran tidak berubah", 7, tree.size());
        Check.isTrue("contains", tree.contains(60) && !tree.contains(65));
    }

    private static void removal() {
        BinarySearchTree<Integer> tree = treeOf(50, 30, 70, 20, 40, 60, 80, 65);
        Check.isTrue("hapus nilai tidak ada", !tree.remove(99));
        tree.remove(20);
        Check.equal("hapus daun", "[50, 30, 70, 40, 60, 80, 65]", tree.levelOrder().toString());
        tree.remove(60);
        Check.equal("hapus satu anak", "[50, 30, 70, 40, 65, 80]", tree.levelOrder().toString());
        tree.remove(50);
        Check.equal("hapus akar dua anak", "[65, 30, 70, 40, 80]", tree.levelOrder().toString());
        for (int value : new int[] {65, 30, 70, 40, 80}) {
            tree.remove(value);
        }
        Check.isTrue("semua terhapus", tree.isEmpty());
    }

    private static void againstTreeSet() {
        Random random = new Random(23);
        BinarySearchTree<Integer> tree = treeOf();
        TreeSet<Integer> expected = new TreeSet<>();
        boolean same = true;
        for (int i = 0; i < 5000 && same; i++) {
            int value = random.nextInt(200);
            same = switch (random.nextInt(3)) {
                case 0 -> tree.insert(value) == expected.add(value);
                case 1 -> tree.remove(value) == expected.remove(value);
                default -> tree.contains(value) == expected.contains(value);
            };
            same = same && tree.size() == expected.size()
                    && tree.toString().equals(expected.toString());
        }
        Check.isTrue("BST sama dengan TreeSet pada 5000 operasi acak", same);
    }

    private static void skewed() {
        BinarySearchTree<Integer> tree = treeOf();
        for (int i = 0; i < 20_000; i++) {
            tree.insert(i);
        }
        Check.equal("pohon miring tidak stack overflow", 20_000, tree.height());
        Check.equal("postOrder pohon miring", 19_999, tree.postOrder().get(0));
    }

    private static void heap() {
        BinaryHeap<Integer> empty = new BinaryHeap<>(Comparator.naturalOrder());
        Check.raises("top heap kosong", NoSuchElementException.class, empty::top);
        Check.raises("extract heap kosong", NoSuchElementException.class, empty::extractTop);

        BinaryHeap<Integer> max = new BinaryHeap<>(Comparator.reverseOrder());
        for (int value : new int[] {4, 9, 2, 7}) {
            max.insert(value);
        }
        Check.equal("max-heap", "[9, 7, 2, 4]", max.toString());

        Random random = new Random(29);
        Integer[] data = new Integer[1000];
        Arrays.setAll(data, i -> random.nextInt(500));
        Integer[] original = data.clone();
        BinaryHeap<Integer> heap = new BinaryHeap<>(data, Comparator.naturalOrder());
        Check.isTrue("bangun heap tidak mengubah sumber", Arrays.equals(original, data));
        Arrays.sort(data);
        boolean ordered = true;
        for (int expected : data) {
            ordered = ordered && heap.extractTop() == expected;
        }
        Check.isTrue("bangun heap dari array", ordered && heap.isEmpty());
    }
}
