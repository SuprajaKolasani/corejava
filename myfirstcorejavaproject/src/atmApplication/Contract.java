package atmApplication;

public interface Contract {
	void deposit(double amount);
	void withDraw(double amount);
	void checkBalance();
	void changePin(int pin);
}
