package oopsConcepts;

public class CreditCardPayment implements Payments {
	
	@Override
	public void makepayment() {
		System.out.println("Make Payment from credit card payment");
	}
}
