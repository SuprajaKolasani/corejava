package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrequencyUsingMap {

	public static void main(String[] args) {

		String s="Ssuprajaa";
		
		Map<Character, Integer> map=new HashMap<>();
		
		char ch[]=s.toCharArray();
		
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
		System.out.println("a - "+map.get('a'));
		
		for(char c:map.keySet()) {
			System.out.println(c+" --> "+map.get(c));
		}
	}

}
