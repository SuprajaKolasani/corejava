package atmApplication;

import java.util.Scanner;

public class Controller {

	public static void main(String[] args) {
		
		CustomerDetailsEncap c1=new CustomerDetailsEncap();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter amount: ");
//		int amount=sc.nextInt();
		
		c1.setAccNumber("37836387");
		c1.setName("Joe");
		c1.setBalance(38377);
		c1.setPin(4356);
		System.out.println(c1.getAccNumber());
		c1.disp();
		
		System.out.println("-------------------------");
	}
	
	
}
