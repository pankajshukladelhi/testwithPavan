package polymorphism;

public class test1 {
	
	String name;
	int age;
	test1(String name,int age){
		
		this.name= "name";
		this.age=age;
		
	}
	
	
	
	public static void main(String args[])
	{
		
		test1 e1= new test1("Pankaj",29);
		//e1.name="Pankaj";
		//e1.age=29;
		
		System.out.println("Name of emp :" + e1.name);
		System.out.println("Age of emp :" + e1.age);

	}
}
