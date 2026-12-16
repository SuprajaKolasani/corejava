package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MergedList {

	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<Integer>();
		l1.add(1);
		l1.add(3);
		l1.add(5);
		System.out.println(l1);
		
		List<Integer> l2=new ArrayList<Integer>(); 
		l2.add(2);
		l2.add(4);
		l2.add(6);
		System.out.println(l2);
		
		l1.addAll(l2);
		
		System.out.println(l1);
		
//		Collections.sort(l1);
//		System.out.println(l1);
		
		
		for(int i=0;i<l1.size();i++) {
			for(int j=1;j<l1.size()-1-i;j++) {
				if(l1.get(j)>l1.get(j+1)) {
					int temp=l1.get(j);
					l1.set(j, l1.get(j+1));
					l1.set(j+1, temp);
				}
			}
		}
		System.out.println(l1);
	}

}
