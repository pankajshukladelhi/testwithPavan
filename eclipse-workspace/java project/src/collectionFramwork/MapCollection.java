//Fruit: Banana, Vegetable: Lemon, which collection do you use to store these values and why?

package collectionFramwork;

import java.util.*;

public class MapCollection {

	public static void main(String[] args) {
		
		//Map<String,List> fooditems=new HashMap<>();
		//Map<String,List> fooditems=new LinkedHashMap<>();
		

		
		
		Map<String,List<String>> fooditems=new TreeMap<>();
		
		fooditems.put("Fruit", Arrays.asList("Banana","Mango","Orange","Apple"));
		
		fooditems.put("Vegetable", Arrays.asList("Lemon","onion"));
		
		
		System.out.println(fooditems);
	
	
		
		

	}

}
