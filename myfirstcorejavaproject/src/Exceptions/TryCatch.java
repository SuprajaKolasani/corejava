package Exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {

	public static void main(String[] args) {
		try {
			int[] arr= {1,2,3,4,5};
			int sum=0;
			double avg=0;
			for(int i=0;i<arr.length;i++) {
				 sum+=arr[i];
			}
			avg=sum/0;
			System.out.println(avg);
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
		try {
			int[] arr= {1,2,3,4,5};
			System.out.println(arr[9]);
		}
		catch(ArrayIndexOutOfBoundsException ae) {
			System.out.println(ae);
		}
		try {
			String name=null;
			System.out.println(name.charAt(0));
		}
		catch(NullPointerException np) {
			System.out.println(np);
		}
		try {
			String name="Suppy";
			System.out.println(name.charAt(8));
		}
		catch(StringIndexOutOfBoundsException se) {
			System.out.println(se);
		}
		try {
			Scanner sc=new Scanner(System.in);
			int id=sc.nextInt();
			System.out.println(id);
		}catch(InputMismatchException ip) {
			System.out.println(ip);
		}
		
	}

}
