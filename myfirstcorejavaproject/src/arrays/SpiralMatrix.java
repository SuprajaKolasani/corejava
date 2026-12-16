package arrays;

public class SpiralMatrix {

    public static void main(String[] args) {

        int[][] arr = new int[3][3];

        int top = 0;
        int bottom = arr.length - 1;
        int left = 0;
        int right = arr[0].length - 1;

        int value = 1;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++) {
                arr[top][j] = value++;
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                arr[i][right] = value++;
            }
            right--;

            for (int j = right; j >= left; j--) {
                arr[bottom][j] = value++;
            }
            bottom--;

            for (int i = bottom; i >= top; i--) {
                arr[i][left] = value++;
            }
            left++;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}