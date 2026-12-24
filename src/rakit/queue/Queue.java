package rakit.queue;

/** ADT queue (FIFO): yang pertama masuk, pertama keluar. */
public interface Queue<T> {

    void enqueue(T value);

    T dequeue();

    T peek();

    int size();

    boolean isEmpty();
}
