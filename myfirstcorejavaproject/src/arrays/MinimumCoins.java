package arrays;

import java.util.Arrays;

public class MinimumCoins {

	public static void main(String[] args) {

		int[] coins= {5,2,1};
		int amount=11;
		int count=0;
		
		Arrays.sort(coins);
		for(int i=coins.length-1;i>=0;i--) {
			while(amount>=coins[i]) {
				amount=amount-coins[i];
				count++;
			}
		}
			System.out.println(count);
	}

}
