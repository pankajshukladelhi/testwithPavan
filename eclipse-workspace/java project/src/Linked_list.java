import java.util.ArrayList;

public class Linked_list {
	
	public static void main(String args[]) {
		
		ArrayList a= new ArrayList();
		a.add("name");
		a.add(40);
		a.add("Male");
		a.add('M');
		
		System.out.println(a);
		
		ArrayList b= new ArrayList();
		b.add("Pan");
		b.add("age");
		b.add("sex");
		b.add(3);
		
		System.out.println(b);
		
		a.addAll(b);
		
		System.out.println(a);
	 a.iterator();
		System.out.println(b);
		
		a.removeAll(b);
		
		
		System.out.println(a);
	}

}
