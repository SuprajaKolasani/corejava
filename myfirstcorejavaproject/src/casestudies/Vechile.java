package casestudies;

import java.util.Scanner;

public class Vechile {

	private static int vechileNumber;
	private static String brand;
	private static int rentPerDay = 1000;
	private static int numberOfDays;

	public int getVechileNumber() {
		return vechileNumber;
	}

	public void setVechileNumber(int vechileNumber) {
		this.vechileNumber = vechileNumber;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getRentPerDay() {
		return rentPerDay;
	}

	public void setRentPerDay(int rentPerDay) {
		this.rentPerDay = rentPerDay;
	}

	void calculateRent(int numberOfDays) {
		System.out.println("Total rent: "+rentPerDay * numberOfDays);
	}

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int choice;

		Car c = new Car();
		Bike b = new Bike();

		do {
			System.out.println("1. Car");
			System.out.println("2. Bike");

			System.out.println("Enter Your choice: ");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("enter vechile number: ");
				vechileNumber = sc.nextInt();
				
				System.out.println("Enter vechile brand: ");
				brand = sc.next();
				
				System.out.println("Enter no of days: ");
				numberOfDays = sc.nextInt();
				display();
				c.calculateRent(numberOfDays);
				break;

			case 2:
				System.out.println("enter vechile number: ");
				vechileNumber = sc.nextInt();
				
				System.out.println("Enter vechile brand: ");
				brand = sc.next();
				
				System.out.println("Enter no of days: ");
				numberOfDays = sc.nextInt();
				display();
				b.calculateRent(numberOfDays);
				break;
			case 3:
				System.out.println("Exit!!");
				break;
			default:
				System.out.println("Invalid choice! Please choose a valid option.");
			}
		} while (choice !=3);
		
		sc.close();

	}

	void display() {
		System.out.println("Vechile Number: " + vechileNumber);
		System.out.println("Vechile brand: " + brand);
		System.out.println("Number of days: "+ numberOfDays);
	}
}

class Car extends Vechile {

	@Override
	void calculateRent(int numberOfDays) {
		System.out.println("Total Rent: " +2000 * numberOfDays);
	}
}

class Bike extends Vechile {
	@Override
	void calculateRent(int numberOfDays) {
		System.out.println("Total rent: "+1500 * numberOfDays);
	}
}
