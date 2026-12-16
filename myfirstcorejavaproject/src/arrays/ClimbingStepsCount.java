package arrays;

import java.util.Scanner;

public class ClimbingStepsCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n=sc.nextInt();
		
		if(n<=2) {
			System.out.println(n);
		}
		
		int prevs1=2;
		int prevs2=1;
		int current=0;
		
		for(int i=3;i<=n;i++) {
			current=prevs1+prevs2;
			prevs2=prevs1;
			prevs1=current;
		}
		System.out.println(prevs1);
	}

}
