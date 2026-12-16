package Exceptions;

import java.util.Scanner;

class InvalidAgeForRegistratonException extends Exception {
	public InvalidAgeForRegistratonException(String s) {
		super(s);
	}
}

class InvalidLicenseNumberException extends Exception{
	public InvalidLicenseNumberException(String s) {
		super(s);
	}
}

class DrivingTestNotQualifiedException extends Exception{
	public DrivingTestNotQualifiedException(String s) {
		super(s);
	}
}

class InsufficientAmountException extends Exception{
	public InsufficientAmountException(String s) {
		super(s);
	}
}

public class License {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		try {
			
			System.out.println("Enter your id: " );
			int id=sc.nextInt();
			
			System.out.println("Enter your age: ");
			int customerAge=sc.nextInt();
			
			System.out.println("Enter your license number: ");
			String licenseNumber=sc.next();
			sc.nextLine();
			
			System.out.println("Your Driving test qualified(true/false): ");
			boolean isDriveTestQualified=sc.nextBoolean();
			
			System.out.println("Enter amount: ");
			double amount=sc.nextDouble();
			
			if(customerAge <18) {
				throw new InvalidAgeForRegistratonException("Age must be greater than or equals to 18");
			}
			
			if(licenseNumber.length()<=8) {
				throw new InvalidLicenseNumberException("Lincense number is wrong, Please check!");
			}
			
			if(!isDriveTestQualified) {
				throw new DrivingTestNotQualifiedException("You must qualify the driving test!");
			}
			
			if(amount < 1500) {
				throw new InsufficientAmountException("Insufficient Amount!");
			}
			
			System.out.println("Successfully registered!!");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		

	}

}
