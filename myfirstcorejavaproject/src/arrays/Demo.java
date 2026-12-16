package arrays;

import java.util.Scanner;

class Shape{
	private int length;
	private int breadth;

	public void area(int length, int breadth) {
		System.out.println("Area:"+ (length*breadth));
	}
}

class Triangle extends Shape{
	
	@Override
	public void area(int length, int breadth) {
		
		System.out.println("Area of Triangle: "+(length*breadth)/2);
	}
}

class Rectangle extends Shape{
	
}
public class Demo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter length: ");
		int l=sc.nextInt();
		
		System.out.println("Enter breadth: ");
		int b=sc.nextInt();
		
		Rectangle r=new Rectangle();
		r.area(l, b);
		
		Triangle t=new Triangle();
		t.area(12, 4);
	}

}
