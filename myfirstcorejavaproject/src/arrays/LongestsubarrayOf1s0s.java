package arrays;

public class LongestsubarrayOf1s0s {

	public static void main(String[] args) {
		int[] arr = { 1, 1, 1, 0, 0, 1, 0 };
		int maxLength = 0;

		for (int i = 0; i < arr.length; i++) {
			int zeroes = 0;
			int ones = 0;

			for (int j = i; j < arr.length; j++) {
				if (arr[j] == 0) {
					zeroes++;
				} else {
					ones++;
				}
				if (zeroes == ones) {
					int length = j - i + 1;

					if (length > maxLength) {
						maxLength = length;
					}
				}
			}
		}
		System.out.println(maxLength);
	}

}
