package polymorphism;

public class poly {
	
	void show(int a)
	{
		System.out.println("x");
	}
	void show(String a)
	{
		System.out.println("b");
	}
	
	public static void main(String[]args) {
	
	 poly p=new poly();
	 p.show("z");
	}
}
