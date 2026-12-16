package collections;

import java.util.ArrayList;
import java.util.Collection;


public class TestDemo1 {

	public static void main(String[] args) {
		Collection c=new ArrayList<>();
		c.add(1);
		c.add(2.3F);
		c.add(56.9);
		c.add('I');
		c.add("String");
		c.add(null);
		
		System.out.println(c);
		
		Collection<String> names=new ArrayList<>();
		names.add("Hello");
		names.add("buddy!!");
		names.add(null);
	
		System.out.println(names);
		for(String s:names) {
			System.out.println(s);
		}
	
	}

}
