package myfirstcorejavaproject;

public class Account {
	int accNo;
	String cName;
	float balance;
	String accStatus;
	static int accNum = 1;
//	
//	Account(){
//		accNo=accNum;
//		accNum++;
//	}

	void display() {
		System.out.println("Accoun number: " + accNo);
		System.out.println("Accountant Name: " + cName);
		System.out.println("Balance: " + balance);
		System.out.println("Accoun status: " + accStatus);
	}

	public static void main(String[] args) {

		Account a1 = new Account();
		a1.accNo = accNum++;
		a1.cName = "Spider Man";
		a1.balance = 4865387;
		a1.accStatus = "Active";
		a1.display();
		System.out.println();

		Account a2 = new Account();
		a2.accNo = accNum++;
		a2.cName = "Iron Man";
		a2.balance = 798567;
		a2.accStatus = "Active";
		a2.display();
		System.out.println();

		Account a3 = new Account();
		a3.accNo = accNum++;
		a3.cName = "Dc Don";
		a3.balance = 5448609;
		a3.accStatus = "Active";
		a3.display();

	}

}
