package myfirstcorejavaproject;

public class EmpStore {
	int empId;
	String empName;
	long  salary;
	float experience;
	String grade;
	boolean permanentStatus;
	
//	boolean b1="true";
//	boolean b2="false";
//	
//	boolean b3=True;
//	boolean b4=False;
//	
//	boolean b5=TRUE;
//	boolean b6=FALSE;
//	
//	boolean b7=0;
//	boolean b8=1;
//	
	
	void displayDetails() {
		System.out.println("Emp ID: "+empId);
		System.out.println("Emp Name: "+empName);
		System.out.println("Emp Salary: "+salary);
		System.out.println("Emp Experince: "+experience);
		System.out.println("Emp Grade: "+grade);
		System.out.println("Emp Permanent Status: "+permanentStatus);
	}
	public static void main(String[] args) {
		System.out.println("****************Our Employees Details***************");
		EmpStore emp1=new EmpStore();
		emp1.empId=1;
		emp1.empName="Super Man";
		emp1.salary=70000;
		emp1.experience=3.8f;
		emp1.grade="A";
		emp1.permanentStatus=false;
		emp1.displayDetails();
		System.out.println();
		
		EmpStore emp2=new EmpStore();
		emp2.empId=2;
		emp2.empName="Spider Man";
		emp2.salary=90000;
		emp2.experience=4.2f;
		emp2.grade="A";
		emp2.permanentStatus=true;
		emp2.displayDetails();
		System.out.println();
		
		EmpStore emp3=new EmpStore();
		emp3.empId=3;
		emp3.empName="Iron Man";
		emp3.salary=90000;
		emp3.experience=4.2f;
		emp3.grade="A";
		emp3.permanentStatus=true;
		emp3.displayDetails();

	}

}
