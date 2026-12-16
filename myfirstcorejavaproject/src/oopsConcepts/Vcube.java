package oopsConcepts;

import java.util.Scanner;

public class Vcube{

	 String brand="uhebj";
	private double price=98792.9;
	
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return this.brand;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	void display() {
		System.out.println("Brand: "+brand);
		System.out.println("Price: "+price);
	}
	
	
	void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		display();
		
		Laptop l=new Laptop();
		Mobile b=new Mobile();
		
		l.display();
		l.CunIDE();
		l.compilecode();
		l.var();
		
		b.display();
		b.makeCall();
		b.takePhoto();
		
		
	}

}





class Laptop extends Vcube{
	int ram=6;
	String processor="i7";
	
	void var() {
		System.out.println("Parent Brand: "+brand);
	}
	
	void CunIDE() {
		System.out.println("CunIDE method");
	}
	
	void compilecode() {
		System.out.println("compilecode() method");
	}
	
	public
	void display() {
		System.out.println("Ram: "+ram);
		System.out.println("Processor: "+processor);
	}
}

class Mobile extends Vcube{
	String camera="camera 55px";
	String battery="500mah";
	
	public void setCamers(String camera) {
		this.camera=camera;
	}
	public String getCamera() {
		return this.camera;
	}
	
	public void setBattery(String battery) {
		this.battery=battery;
	}
	public String getBattery() {
		return this.battery;
	}
	
	void makeCall() {
		System.out.println("Make a call!");
	}
	void takePhoto() {
		System.out.println("You can take photo");
	}
	void display() {
		System.out.println("Camera: "+camera);
		System.out.println("Battery: "+battery);
	}
}
