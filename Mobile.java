package myfirstcorejavaproject;

public class Mobile {

	static String brand = "Samsung";
	String model;
	int price;
	String ram;

	static {
		System.out.println("Welcome to our store");
	}

	{
		System.out.println("Object created");
	}

	static void details() {

		System.out.println("New brand Launched");
		brand="Nothing";
	}

	void display() {
		System.out.println("Mobile brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Price: " + price);
		System.out.println("Ram: " + ram);

	}

	public static void main(String[] args) {
		Mobile m1 = new Mobile();

		m1.model = "S25";
		m1.price = 87000;
		m1.ram = "8gb";
		m1.display();
		System.out.println();

		Mobile m2 = new Mobile();

		m2.model = "S26";
		m2.price = 92000;
		m2.ram = "6+2gb";
		m2.display();
		System.out.println();

		details();
		Mobile m3 = new Mobile();
		//m3.brand = "Nothing";
		m3.model = "i7";
		m3.price = 95000;
		m3.ram = "8gb";
		m3.display();

	}

}
