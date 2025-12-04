//(Orange, Apple, Banana, Kiwi, Orange) : Which collection do you use to store these values in alphabetical order?


package collectionFramwork;

import java.util.*;



public class SetCollection {
	
	public static void main(String args[]) {
	
	String[] fruits= new String[] {"Orange", "Apple", "Banana", "Kiwi", "Orange"};
	Set<String> st1= new TreeSet<>(Arrays.asList(fruits));
	Set<String> st2= new HashSet<>(Arrays.asList(fruits));
	List<String> st3= new ArrayList<>(Arrays.asList(fruits));
	List<String> st4= new LinkedList<>(Arrays.asList(fruits));
	
	System.out.println(st1);
	System.out.println(st2);
	System.out.println(st3); 
	System.out.println(st4);
	
	} 
}