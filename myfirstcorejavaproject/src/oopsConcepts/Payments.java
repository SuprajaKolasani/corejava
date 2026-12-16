package oopsConcepts;

public interface Payments {
	abstract void makepayment();
	static final int min_Amount=1200;
	default void displaymessage() {
		System.out.println("Welcome to HP banking!");
		System.out.println("Minimun amount: "+min_Amount);
	}
}
