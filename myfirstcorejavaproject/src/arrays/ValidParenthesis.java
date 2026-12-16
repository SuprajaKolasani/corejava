package arrays;

import java.util.Stack;

public class ValidParenthesis {

	public static void main(String[] args) {

		String s = "([]))";
		boolean valid=true;
		Stack<Character> stack = new Stack<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == '(' || ch == '[' || ch == '{') {
				stack.push(ch);
			}
			else {
				if(stack.isEmpty()) {
					valid=false;
					break;
				}
				char top=stack.pop();
				if(ch==')' && top!='(') {
					valid=false;
					break;
				}
				if(ch=='[' && top!=']') {
					valid=false;
					break;
				}
				if(ch=='{' && top!='}') {
					valid=false;
					break;
				}
			}
		}
		if(!stack.isEmpty()) {
			valid=false;
		}
		
		if(valid) {
			System.out.println("Valis parenthesis");
		}
		else {
			System.out.println("Not valid");
		}
	}
}