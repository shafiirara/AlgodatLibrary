package rakit.test;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Random;
import rakit.queue.ArrayQueue;
import rakit.queue.LinkedQueue;
import rakit.queue.PriorityQueue;
import rakit.queue.Queue;

final class QueueTest {

    private QueueTest() {
    }

    static void run() {
        fifo("linked", new LinkedQueue<>());
        fifo("array", new ArrayQueue<>(2));
        Check.raises("kapasitas nol", IllegalArgumentException.class, () -> new ArrayQueue<>(0));

        ArrayQueue<Integer> wrapped = new ArrayQueue<>(3);
        wrapped.enqueue(1);
        wrapped.enqueue(2);
        wrapped.enqueue(3);
        wrapped.dequeue();
        wrapped.enqueue(4); // berputar ke slot depan
        wrapped.enqueue(5); // membesar ketika front tidak di indeks 0
        Check.equal("array berputar lalu membesar", "[2, 3, 4, 5]", wrapped.toString());

        priority();
    }

    private static void fifo(String name, Queue<Integer> queue) {
        Check.raises(name + " dequeue kosong", NoSuchElementException.class, queue::dequeue);
        Check.raises(name + " peek kosong", NoSuchElementException.class, queue::peek);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        Check.equal(name + " teks", "[1, 2, 3]", queue.toString());
        Check.equal(name + " peek", 1, queue.peek());
        Check.equal(name + " dequeue", 1, queue.dequeue());
        Check.equal(name + " ukuran", 2, queue.size());
        queue.dequeue();
        queue.dequeue();
        Check.isTrue(name + " kosong lagi", queue.isEmpty());
        againstJava(name, queue, new java.util.ArrayDeque<>());
    }

    private static void priority() {
        Queue<Integer> smallestFirst = new PriorityQueue<>(Comparator.naturalOrder());
        Check.raises("prioritas dequeue kosong", NoSuchElementException.class, smallestFirst::dequeue);
        Check.raises("prioritas peek kosong", NoSuchElementException.class, smallestFirst::peek);
        againstJava("prioritas", smallestFirst, new java.util.PriorityQueue<>());

        Queue<Integer> largestFirst = new PriorityQueue<>(Comparator.reverseOrder());
        largestFirst.enqueue(5);
        largestFirst.enqueue(9);
        largestFirst.enqueue(7);
        Check.equal("prioritas terbalik", 9, largestFirst.dequeue());
    }

    private static void againstJava(String name, Queue<Integer> actual, java.util.Queue<Integer> expected) {
        Random random = new Random(13);
        boolean same = true;
        for (int i = 0; i < 5000 && same; i++) {
            if (expected.isEmpty() || random.nextInt(5) < 3) {
                int value = random.nextInt(1000);
                expected.add(value);
                actual.enqueue(value);
            } else {
                same = expected.remove().equals(actual.dequeue());
            }
            same = same && expected.size() == actual.size();
        }
        Check.isTrue(name + " sama dengan java.util pada 5000 operasi acak", same);
    }
}
