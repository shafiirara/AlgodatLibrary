package rakit.stack;

/** ADT stack (LIFO): yang terakhir masuk, pertama keluar. */
public interface Stack<T> {

    void push(T value);

    T pop();

    T peek();

    int size();

    boolean isEmpty();
}
