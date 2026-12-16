package oopsConcepts;

public class Bank {

	public static void main(String[] args) {
		NetBankingPayment n=new NetBankingPayment();
		CreditCardPayment c= new CreditCardPayment();
		UPIPayment u= new UPIPayment();
		
		n.makepayment();
		u.makepayment();
		c.makepayment();
		
		c.displaymessage();
		
	}

}
