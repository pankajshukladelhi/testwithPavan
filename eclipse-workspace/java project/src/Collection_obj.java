import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Collection_obj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*	------------------------------------
	 	ArrayList<Integer> al= new ArrayList<Integer>();
		
		al.add(100);
		al.add("pankaj");
		al.add('s');
		
		System.out.println(al);
		
		ArrayList al2= new ArrayList();
		al2.add("aaa");
		al2.add('m');
		al2.add(500);
		System.out.println(al2);
		
		al.addAll(al2);
		
		System.out.println(al);
		System.out.println(al.add(1000));
		System.out.println(al);
		
		al.remove(1);
		System.out.println(al);
		
	-------------------------------------------	*/
	List<Integer> l=new ArrayList<Integer>();
	
	l.add(2);
	l.add(3);
	l.add(100);
	l.add(null);
	l.add(null);
	System.out.println(l);
	
	Set s= new HashSet();
	s.add(300);
	s.add(300);
	s.add(400);
	s.add('x');
	s.add(null);
	s.add(null);
	System.out.println(s);
	
	
	
		
		
		

	}

}
