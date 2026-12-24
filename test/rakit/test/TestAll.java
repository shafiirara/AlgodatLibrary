package rakit.test;

/** Menjalankan semua pengujian. Program berakhir dengan kode 1 jika ada yang gagal. */
public final class TestAll {

    private TestAll() {
    }

    public static void main(String[] args) {
        run("list ", ListTest::run);
        run("stack", StackTest::run);
        run("queue", QueueTest::run);
        run("sort ", SortTest::run);
        run("tree ", TreeTest::run);
        run("graph", GraphTest::run);
        System.out.println("TOTAL : " + Check.passed() + " lulus, " + Check.failed() + " gagal");
        if (Check.failed() > 0) {
            System.exit(1);
        }
    }

    private static void run(String name, Runnable tests) {
        int passedBefore = Check.passed();
        int failedBefore = Check.failed();
        tests.run();
        System.out.println(name + " : " + (Check.passed() - passedBefore) + " lulus, "
                + (Check.failed() - failedBefore) + " gagal");
    }
}
