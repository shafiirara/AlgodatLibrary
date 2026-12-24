package rakit.test;

import java.util.Objects;

/** Alat uji kecil pengganti JUnit supaya proyek tidak butuh library luar. */
final class Check {

    private static int passed;
    private static int failed;

    private Check() {
    }

    static void equal(String name, Object expected, Object actual) {
        isTrue(name + " (harapan " + expected + ", hasil " + actual + ")",
                Objects.equals(expected, actual));
    }

    static void isTrue(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("  GAGAL: " + name);
        }
    }

    /** Memastikan sebuah aksi melempar exception dengan tipe tertentu. */
    static void raises(String name, Class<? extends Exception> type, Runnable action) {
        try {
            action.run();
            isTrue(name + " (tidak ada exception)", false);
        } catch (RuntimeException e) {
            isTrue(name + " (malah " + e + ")", type.isInstance(e));
        }
    }

    static int passed() {
        return passed;
    }

    static int failed() {
        return failed;
    }
}
