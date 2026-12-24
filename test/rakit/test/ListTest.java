package rakit.test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.function.Supplier;
import rakit.list.CircularLinkedList;
import rakit.list.DoublyLinkedList;
import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;

final class ListTest {

    private ListTest() {
    }

    static void run() {
        contract("singly", SinglyLinkedList::new);
        contract("doubly", DoublyLinkedList::new);
        contract("circular", CircularLinkedList::new);
        reverse();
        backward();
        rotate();
    }

    /** Uji yang sama dijalankan pada ketiga implementasi. */
    private static void contract(String name, Supplier<LinearList<Integer>> maker) {
        LinearList<Integer> list = maker.get();
        Check.isTrue(name + " awal kosong", list.isEmpty());
        Check.equal(name + " teks kosong", "[]", list.toString());
        Check.raises(name + " removeFirst kosong", NoSuchElementException.class, list::removeFirst);
        Check.raises(name + " removeLast kosong", NoSuchElementException.class, list::removeLast);
        Check.raises(name + " get kosong", IndexOutOfBoundsException.class, () -> list.get(0));

        list.addLast(20);
        list.addFirst(10);
        list.addLast(40);
        list.insert(2, 30);
        Check.equal(name + " tambah dan sisip", "[10, 20, 30, 40]", list.toString());
        Check.equal(name + " indexOf ada", 2, list.indexOf(30));
        Check.equal(name + " indexOf tidak ada", -1, list.indexOf(99));
        Check.isTrue(name + " contains", list.contains(40));
        Check.equal(name + " set mengembalikan nilai lama", 20, list.set(1, 25));
        Check.raises(name + " insert di luar batas", IndexOutOfBoundsException.class,
                () -> list.insert(5, 0));
        Check.raises(name + " insert negatif", IndexOutOfBoundsException.class,
                () -> list.insert(-1, 0));
        Check.raises(name + " removeAt di luar batas", IndexOutOfBoundsException.class,
                () -> list.removeAt(4));
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            iterator.next();
        }
        Check.raises(name + " iterator habis", NoSuchElementException.class, iterator::next);

        list.clear();
        list.addLast(null);
        Check.equal(name + " bisa dipakai lagi dan menerima null", 0, list.indexOf(null));

        compareWithArrayList(name, maker.get());
    }

    /** 3000 operasi acak, hasilnya selalu dibandingkan dengan java.util.ArrayList. */
    private static void compareWithArrayList(String name, LinearList<Integer> actual) {
        Random random = new Random(7);
        List<Integer> expected = new ArrayList<>();
        boolean same = true;
        for (int step = 0; step < 3000 && same; step++) {
            int value = random.nextInt(100);
            int size = expected.size();
            switch (random.nextInt(size == 0 ? 3 : 8)) {
                case 0 -> {
                    expected.add(0, value);
                    actual.addFirst(value);
                }
                case 1 -> {
                    expected.add(value);
                    actual.addLast(value);
                }
                case 2 -> {
                    int index = random.nextInt(size + 1);
                    expected.add(index, value);
                    actual.insert(index, value);
                }
                case 3 -> same = expected.remove(0).equals(actual.removeFirst());
                case 4 -> same = expected.remove(size - 1).equals(actual.removeLast());
                case 5 -> {
                    int index = random.nextInt(size);
                    same = expected.remove(index).equals(actual.removeAt(index));
                }
                case 6 -> {
                    int index = random.nextInt(size);
                    same = expected.set(index, value).equals(actual.set(index, value));
                }
                default -> {
                    int index = random.nextInt(size);
                    same = expected.get(index).equals(actual.get(index));
                }
            }
            same = same && expected.size() == actual.size()
                    && expected.toString().equals(actual.toString());
        }
        Check.isTrue(name + " sama dengan ArrayList pada 3000 operasi acak", same);
    }

    private static void reverse() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.reverse();
        Check.equal("reverse kosong", "[]", list.toString());
        for (int i = 1; i <= 4; i++) {
            list.addLast(i);
        }
        list.reverse();
        list.addLast(0); // memastikan tail ikut diperbarui
        Check.equal("reverse", "[4, 3, 2, 1, 0]", list.toString());
    }

    private static void backward() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("a");
        list.addLast("b");
        list.addLast("c");
        StringBuilder text = new StringBuilder();
        for (String item : list.backward()) {
            text.append(item);
        }
        Check.equal("backward", "cba", text.toString());
    }

    private static void rotate() {
        CircularLinkedList<Integer> list = new CircularLinkedList<>();
        list.rotate();
        Check.isTrue("rotate kosong aman", list.isEmpty());
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.rotate();
        Check.equal("rotate", "[2, 3, 1]", list.toString());
        list.rotate();
        list.rotate();
        Check.equal("rotate penuh kembali ke awal", "[1, 2, 3]", list.toString());
    }
}
