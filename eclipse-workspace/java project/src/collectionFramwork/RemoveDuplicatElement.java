package collectionFramwork;

import java.util.*;

public class RemoveDuplicatElement {
	
	public static void main(String args[]) {
		
		ArrayList<String> list= new ArrayList<String>();
		list.add("banana");
		list.add("graps");
		list.add("mango");
		list.add("apple");
		list.add("banana");
		list.add("graps");
	System.out.println("Fruit items list are:" +list);

	Set<String> hs= new HashSet<String>(list);
	
	System.out.println("Unique item list are:" +hs);
	
	

		
		
	}

}