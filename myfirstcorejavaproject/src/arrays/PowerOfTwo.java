package arrays;

import java.util.Scanner;

public class PowerOfTwo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		
		boolean isPower=false;
		for(int i=0;i<n;i++) {
			if(n==1<<i) {
				isPower=true;
			}
		}
		if(isPower) {
			System.out.println(n +" is root of 2!!");
		}
		else {
			System.out.println("Not a power of 2");
		}
	}
}
