package arrays;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		int[] arr= {3,73,2,78,34,88,46,52};
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==n) {
				found=true;
				System.out.println("Element found at index: "+i);
				break;
			}
		}
		
		if(!found) {
			System.out.println("Element not found!!");
		}
	}

}
