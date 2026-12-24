package rakit.sort;

/** Lima algoritma sorting untuk array int. Semuanya mengurutkan dari kecil ke besar. */
public class Sorting {

    private Sorting() {
    }

    /** Menukar tetangga yang salah urut. Berhenti jika tidak ada pertukaran. O(n^2). */
    public static void bubble(int[] data) {
        boolean swapped = true;
        for (int end = data.length - 1; end > 0 && swapped; end--) {
            swapped = false;
            for (int i = 0; i < end; i++) {
                if (data[i] > data[i + 1]) {
                    swap(data, i, i + 1);
                    swapped = true;
                }
            }
        }
    }

    /** Mencari yang terkecil lalu menaruhnya di depan. O(n^2). */
    public static void selection(int[] data) {
        for (int start = 0; start < data.length - 1; start++) {
            int smallest = start;
            for (int i = start + 1; i < data.length; i++) {
                if (data[i] < data[smallest]) {
                    smallest = i;
                }
            }
            swap(data, start, smallest);
        }
    }

    /** Menyisipkan tiap angka ke posisi yang tepat, seperti menyusun kartu. O(n^2). */
    public static void insertion(int[] data) {
        for (int i = 1; i < data.length; i++) {
            int current = data[i];
            int position = i;
            while (position > 0 && data[position - 1] > current) {
                data[position] = data[position - 1];
                position--;
            }
            data[position] = current;
        }
    }

    /** Membagi dua, mengurutkan masing-masing, lalu menggabungkan. O(n log n). */
    public static void merge(int[] data) {
        if (data.length < 2) {
            return;
        }
        int middle = data.length / 2;
        int[] left = new int[middle];
        int[] right = new int[data.length - middle];
        for (int i = 0; i < data.length; i++) {
            if (i < middle) {
                left[i] = data[i];
            } else {
                right[i - middle] = data[i];
            }
        }
        merge(left);
        merge(right);

        int l = 0;
        int r = 0;
        for (int i = 0; i < data.length; i++) {
            boolean takeLeft = r == right.length || (l < left.length && left[l] <= right[r]);
            data[i] = takeLeft ? left[l++] : right[r++];
        }
    }

    /** Memisahkan angka yang lebih kecil dan lebih besar dari pivot. Rata-rata O(n log n). */
    public static void quick(int[] data) {
        quick(data, 0, data.length - 1);
    }

    private static void quick(int[] data, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivot = data[(low + high) / 2];
        int left = low;
        int right = high;
        while (left <= right) {
            while (data[left] < pivot) {
                left++;
            }
            while (data[right] > pivot) {
                right--;
            }
            if (left <= right) {
                swap(data, left, right);
                left++;
                right--;
            }
        }
        quick(data, low, right);
        quick(data, left, high);
    }

    private static void swap(int[] data, int a, int b) {
        int temporary = data[a];
        data[a] = data[b];
        data[b] = temporary;
    }
}
