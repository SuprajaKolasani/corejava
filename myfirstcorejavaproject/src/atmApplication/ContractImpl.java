package atmApplication;

public class ContractImpl implements Contract {
	static CustomerDetailsEncap c;

	public ContractImpl(CustomerDetailsEncap c) {
		this.c = c;
	}

	@Override
	public void deposit(double amount) {
		System.out.println("Deposit amount");
		System.out.println(c.getBalance()+amount);
	}

	@Override
	public void withDraw(double amount) {
		System.out.println("Withraw amount");
		System.out.println(c.getBalance()-amount);
	}

	@Override
	public void checkBalance() {
		System.out.println("CheckBalance");
		System.out.println(c.getBalance());
	}

	@Override
	public void changePin(int pin) {
		System.out.println("Change Pin");
		c.setPin(pin);
	}

}
