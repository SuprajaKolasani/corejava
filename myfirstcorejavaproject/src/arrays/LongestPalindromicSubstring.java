package arrays;

public class LongestPalindromicSubstring {

	public static void main(String[] args) {
		String s = "ababaa";

		String result = "";

		for (int i = 0; i < s.length(); i++) {
			String odd = expand(s, i, i);
			String even = expand(s, i, i + 1);

			if (odd.length() > result.length()) {
				result = odd;
			}
			if (even.length() > result.length()) {
				result = even;
			}
		}

		System.out.println(result);

	}

	private static String expand(String s, int left, int right) {
		while (left >= 0 && right < s.length()) {
			if (s.charAt(left) == s.charAt(right)) {
				left--;
				right++;
			} else {
				break;
			}
		}
		return s.substring(left + 1, right);
	}

}
