package arrays;

public class Inheritance {
	
	public static void main(String[] args) {
//		Guest g new Guest();
//		g.Hello();
	}

}

class Guest{
	private int a=10;
	private int b;
	
	static void host(int a) {
		System.out.println("Static method: "+a);
	}
	
	private String Hello() {
		return "Heylo..";
	}
}

class Owner extends Guest{
	
	private String Hello() {
		return "Heylo..";
	}
	static void host(int a) {
		System.out.println("Static method: "+a);
	}
}