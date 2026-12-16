package arrays;

import java.util.Scanner;

public class FirstBadVersion {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int firstBad=6;
		
		
		for(int i=1;i<=n;i++) {
		
			if(i<=firstBad) {
				System.out.println("false");
			}
			else {
				System.out.println("true;");
			}
		}
	}

}
