package arrays;

import java.util.Arrays;

public class PascalsTriangle {

	public static void main(String[] args) {
		int n = 4;
		for (int i = 0; i < n; i++) {
			int value = 1;
			for (int j = 0; j <= i; j++) {
				System.out.print(value +" ");
				value =value* (i - j) / (j + 1);
			}
			System.out.println();
		}

//		int n=4;
//		int[][] result=new int[n][];
//		
//		for(int i=0;i<n;i++) { //rows
//			result[i]=new int[i+1]; // to add one col
//			for(int j=0;j<=i;j++) { //cols
//				if(j==0||j==i) {
//					result[i][j]=1;
//				}else {
//					result[i][j]=result[i-1][j-1]+result[i-1][j];
//				}
//			}
//		}
//		for(int i=0;i<n;i++) {
//			System.out.println(Arrays.toString(result[i]));
//		}

//		int n = 5;
//		int row = 3;
//		int[][] result = new int[n][];
//		for (int i = 0; i < n; i++) {
//			result[i] = new int[i + 1];
//
//			for (int j = 0; j <= i; j++) {
//				if(j==0 || j==i) {
//					result[i][j]=1;
//				}else {
//					result[i][j] = result[i - 1][j - 1] + result[i - 1][j];
//				}
//			}
//			if (i == row) {
//				System.out.println(Arrays.toString(result[i]));
//				break;
//			}
//		}
	}

}
