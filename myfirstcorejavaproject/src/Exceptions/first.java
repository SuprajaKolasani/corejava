package Exceptions;

import java.util.Scanner;

public class first {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		try {
//			int i = sc.nextInt();
//			System.out.println(i);
//			sc.nextLine();
//
//		} catch (Exception e) {
//			System.err.println(e);
//		}
//		System.out.println("After first Catch blk");
//
//		try {
//			System.out.println("Enter string:");
//			sc.nextLine();
//			String s = sc.next();
//			System.out.println(s);
//		} catch (Exception i) {
//			i.printStackTrace();
//		}
//		
//		try {
//			int a=sc.nextInt();
//			int b=sc.nextInt();
//			System.out.println(a/b);
//		} 
//		catch(Exception e) {
//			System.out.println(e);
//		}
		
//		try {
//			System.out.println("try");
//			System.out.println(10/0);
//		}
//		finally {
//			System.out.println("Finally");
//		}

		
		try {
			System.out.println("try");
//			System.out.println(10/0);
//			System.out.println(0/0);
			
//			System.out.println(10/0.0);
//			System.out.println(10.0/0);
//			System.out.println(10/0.0);
//			System.out.println(0.0/0);
			System.out.println(10.0/0.0);
		}
		catch(Exception e){
			System.out.println("catch");
			System.out.println(e);
		}finally {
			System.out.println("Finally");
		}

	}

}
