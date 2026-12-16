package arrays;

public class MergeSortedArrays {

    public static void main(String[] args) {

        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};

        int[] c = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        for (; i < a.length && j < b.length; k++) {

            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
        }

        for (; i < a.length; i++, k++) {
            c[k] = a[i];
        }

        for (; j < b.length; j++, k++) {
            c[k] = b[j];
        }

        for (int x = 0; x < c.length; x++) {
            System.out.print(c[x] + " ");
        }
    }
}