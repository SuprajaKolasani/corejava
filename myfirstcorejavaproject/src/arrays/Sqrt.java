package arrays;

import java.util.Scanner;

public class Sqrt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double x = sc.nextInt();

        if (x == 0) {
            System.out.println("0");
            return;
        }

        double low = 0;
        double high = x;
        double result = 0;

        for (int i = 0; i < 50; i++) {

            double mid = (low + high) / 2;

            if (mid * mid <= x) {
                result = mid;
                low = mid;
            } else {
                high = mid;
            }
        }

        System.out.println(result);
    }
}
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//
//		int n1 = 0;
//		int n2 = 1;
//		int n3 = 0;
//
//		if (n == 1) {
//			System.out.println("1");
//		} else {
//			for (int i = 1; i < n; i++) {
//
//				n3 = n1 + n2;
//
//				n1 = n2;
//				n2 = n3;
//			}
//			System.out.println(n3);
//		}

