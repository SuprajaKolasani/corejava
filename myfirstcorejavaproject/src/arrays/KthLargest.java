package arrays;

import java.util.Scanner;

public class KthLargest {

	public static void main(String[] args) {
		int[] arr= {9,67,34,74,95};
		Scanner sc=new Scanner(System.in);
		
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			
		}
		
		int k=sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			if(i==k) {
				System.out.println(arr[i-1]);
			}
		}
		
	}

}
