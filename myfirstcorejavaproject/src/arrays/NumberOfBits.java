package arrays;

import java.util.Scanner;

public class NumberOfBits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int[] arr= new int[32];
		int index=0;
		int rem=0;
		while(n>0) {
			rem=n%2;
			arr[index]=rem;
			n=n/2;
			
			index++;
		}
		for(int i=index-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		
		 System.out.println();
		int count=0;
		for(int i=index-1;i>=0;i--) {
			if(arr[i]==1) {
				count++;
			}
		}
		System.out.println(count);
	}

}
