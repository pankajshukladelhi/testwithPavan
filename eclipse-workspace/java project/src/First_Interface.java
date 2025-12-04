	interface First_Interface {
	
	 
	int b=20,a=10;
	
	public void move();
	public void run();

}
	
	 class X implements First_Interface {
		
		public void move() {
			
			System.out.println("My move1 method");
		}
	
public void run() {
			
			System.out.println("My run1 method");
		}
	
}
	
	class Main{
		
		public static void main(String[] args) {
			X x=new X();
			
			x.move();
			x.run();
		
	}
	}

