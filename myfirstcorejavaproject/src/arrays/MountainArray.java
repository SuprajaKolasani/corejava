package arrays;

import java.util.Arrays;

public class MountainArray {

    public static void main(String[] args) {

        int[] arr = {1, 5, 2, 4, 7, 9, 8, 5};

        int max = arr[0];
        int maxIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        int temp = 0;

        for (int i = 0; i < maxIndex; i++) {
            for (int j = i + 1; j < maxIndex; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int i = maxIndex + 1; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}