package arrays;

public class Anagram {

	public static void main(String[] args) {
		String s = "abc";
		String t = "abbc";
		
		if(s.length()!=t.length()) {
			System.out.println("Not anagram");
		}
		char temp=0;
		char[] ss=s.toCharArray();
		char[] tt=t.toCharArray();
		for(int i=0;i<s.length();i++) {
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)>s.charAt(j)) {
					temp=s.charAt(i);
//					s.charAt(i)=s.charAt(j);
				}
			}
		}
		
		
		
//		boolean anagram = true;
//		int[] count = new int[26];
//
//		if (s.length() != t.length()) {
//			anagram = false;
//		}
//		else {
//			for (int i = 0; i < s.length(); i++) {
//				count[s.charAt(i) - 'a']++;
//				count[t.charAt(i) - 'a']--;
//			}
//
//			for (int i = 0; i < count.length; i++) {
//				if (count[i] != 0) {
//					anagram = false;
//					break;
//				} 
//			}
//		}
//		
//		if(anagram) {
//			System.out.println("Anagram");
//		}else {
//			System.out.println("Not anagram");
//		}
	}

}
