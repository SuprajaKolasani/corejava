package arrays;

import java.util.Scanner;

public class TickTocToe {

	static Scanner sc = new Scanner(System.in);

	static char[][] board = new char[3][3];
	static char player = 'X';

	static void printboard() {
		System.out.println("-------------");
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {
				System.out.print("| " + board[i][j] + " ");
			}
			System.out.println("|");
			System.out.println("-------------");
		}
	}

	public static void main(String[] args) {
		
		for(int i=0;i<board.length;i++) {
			for(int j=0;j<board[i].length;j++) {
				board[i][j]=' ';
			}
		}
		while(true) {
			System.out.println("======================");
			printboard();
			
			System.out.println(player +"Your turn!");
			System.out.println("Enter your roe number(0-2)");
			int row=sc.nextInt();
			System.out.println("Enter your column number(0-2)");
			int col=sc.nextInt();
			if(row <0 || row >2 || col<0 || col>2 || board[row][col]!=' ') {
				System.out.println("Invalid position, Please choose again.");	
			}
			else {
					board[row][col]=player;
			}
			
			
			if(Winner()) {
				System.out.println("Congratulation "+player+" You won!!");
			}
		}
		
	}

	static boolean Winner() {
		
		return false;
	}

}
