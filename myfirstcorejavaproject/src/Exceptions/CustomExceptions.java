package Exceptions;

import java.util.Scanner;

class InvalidVoterIdException extends Exception{
	public InvalidVoterIdException(String message) {
		super(message);
		
	}
}

class InvalidAgeException extends Exception{
	public InvalidAgeException(String message) {
		super(message);
	}
}

public class CustomExceptions {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter your voter id: ");
			String voterId = sc.nextLine();

			System.out.println("Enter your name: ");
			String name = sc.nextLine();

			System.out.println("Enter your age: ");
			int age = sc.nextInt();

			sc.nextLine();
			if (voterId.length() != 6) {
				throw new InvalidVoterIdException("Invalid voter id");
			}
			
			if(age<18) {
				throw new InvalidAgeException("Age must be greater than 18.");
			}
			
			System.out.println(name+ " can vote.");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
}

