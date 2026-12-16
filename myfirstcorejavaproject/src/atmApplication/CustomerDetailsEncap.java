package atmApplication;

public class CustomerDetailsEncap {
	private String name;
	private String accNumber;
	private double balance;
	private int pin;
	
	CustomerDetailsEncap(){
		System.out.println("No-arg");
	}
	
	CustomerDetailsEncap(String name, String accNumber, double balance, int pin){
		super();
		this.name=name;
		this.accNumber=accNumber;
		this.balance=balance;
		this.pin=pin;
	}
	
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return this.name;
	}
	public String getAccNumber() {
		return accNumber;
	}
	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	
void disp() {
	System.out.println(accNumber);
	System.out.println(balance);
	System.out.println(pin);
}

}
