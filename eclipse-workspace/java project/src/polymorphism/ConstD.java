package polymorphism;

public class ConstD {
	
	        ConstD(){
		System.out.println("Return of this constructor");
		
	}
}
	 class Sub extends ConstD{
		 
		 String Sub() {
			 
			 System.out.println("hello sub class");
		 }
		 
	 } 
	
	public static void main(String[] args) {
			
		ConstD s=new ConstD();
		System.out.println(s.ConstD());
	}

}
