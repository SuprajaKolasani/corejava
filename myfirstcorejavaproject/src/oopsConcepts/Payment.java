package oopsConcepts;

import java.util.Scanner;

public class Payment {

	static Scanner sc = new Scanner(System.in);
	String customerName;
	double amount;

	public Payment(String customerName, double amount) {
		super();
		this.customerName = customerName;
		this.amount = amount;
	}

	void makePayment() {
		System.out.println("Payment method from parent class");
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

	}
}

	class upi extends Payment {
		String upiId;

		public upi(String customerName, double amount, String upiId) {
			super(customerName, amount);
			this.upiId = upiId;
		}

		void makePayment() {
			System.out.println("Enter UPI id: ");
			if (upiId.matches("^[a-zA-Z0-9.\\-_]{3,45}@[a-zA-Z0-9]{2,15}$")) {
				System.out.println("UPI id is valid!");
			}
		}

	}
	
	class CardPayment extends Payment{
		String cardNum;
		String cvv="0";
		public CardPayment(String customerName, double amount, String cardNum) {
			super(customerName, amount);
			this.cardNum=cardNum;
			
			if(cardNum.matches("^\\d{13,19}$") && cvv.matches("^\\d{3}$")) {
				System.out.println("Card number is valid!!");
			}
		}
	}
	
	class CashPayment extends Payment{
		
		double cash;
		public CashPayment(String customerName, double amount, double cash) {
			super(customerName, amount);
			this.cash=cash;
//		}
//		
//		if(amount>5000) {
//			System.out.println("Sufficient amount!");
//		}
//		 
//		void remainingBalance() {
//			System.out.println("Remaining amount:"+(amount-cash));
//		}
	}
	}
	
