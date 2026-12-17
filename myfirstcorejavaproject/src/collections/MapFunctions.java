package collections;

import java.util.HashMap;
import java.util.Map;

public class MapFunctions {

	public static void main(String[] args) {
		Map<Integer, String> map=new HashMap<>();
		
		map.put(18, "Virat");
		map.put(45, "Rohit");
		map.put(7, "Dhoni");
		map.put(77, "Subhman");
		map.put(1, "K L Rahul");
		map.put(93, "Bhumrah");
		map.put(33, "Hardhik");
		
		System.out.println(map);
		
		System.out.println(map.get(18));//virat
		System.out.println(map.get(8));//null
		
		System.out.println(map.containsKey(7));//true
		System.out.println(map.containsKey(98));//false
		
		System.out.println(map.remove(33));//Hradhik
		System.out.println(map.remove(89));
		
		System.out.println(map.size());
		System.out.println(map.isEmpty());
		
		
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
		    System.out.println(entry.getKey() + ": " + entry.getValue());
		}

//		for(int i: map.keySet()) {
//			System.out.println(i +"-->"+map.get(i));
//		}

	}

}
