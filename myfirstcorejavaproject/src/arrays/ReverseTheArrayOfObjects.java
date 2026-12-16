package arrays;

import java.util.Arrays;

public class ReverseTheArrayOfObjects { 

	public static void main(String[] args) {
		Object[] a= {10, new Object[] {1, 2, 3}, 30, new Object[] {4, 5, 6}};
		for(int i=a.length-1;i>=0;i--) {
			if(a[i] instanceof Object[]) {
				Object[] obj=(Object[]) a[i];
				
			}
			else {
				System.out.println(a[i]);
			}
		}
	}

}
