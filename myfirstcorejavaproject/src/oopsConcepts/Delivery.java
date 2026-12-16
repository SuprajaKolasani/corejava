package oopsConcepts;

import java.util.Scanner;

public class Delivery {

	int deliveryId;
	String partnerName;
	double distance; 
	
	public void Charge() {
		System.out.println("Please pay the charge!");
	}
	
	static class BikeDelivery extends Delivery{
		public void charge(double distance) {
			System.out.println("Charge for bike: "+ (distance * 10));
		}
	}
	
	class cycleDelivery extends Delivery{
		public void charge(double distance) {
			System.out.println("Charge for bike: "+ (distance * 5));
		}
	}
	
	class ExpressDelivery extends Delivery{
		public void charge(double distance) {
			System.out.println("Charge for bike: "+ (distance * 20));
		}
	}
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		BikeDelivery b1= new BikeDelivery();
		Delivery d=new Delivery();
		int choice;
		
		System.out.println("Enter delivry id: ");
		d.deliveryId=sc.nextInt();
		
		System.out.println("Enter Patner name: ");
		d.partnerName=sc.next();
		
		System.out.println("Enetr your distance: ");
		d.distance=sc.nextDouble();
	}

	private static void display() {
		System.out.println("1.Bike Service");
		System.out.println("2.Cycle Service");
		System.out.println("3.Express Service:");
		
		
	}

}
