package understand_interface;

public interface First_Interface {

	int a=10;   //public static final
	int b=20;
	
	public void move(); //public abstract
	public void run();
	
	public static void runbyke() {
		System.out.println("my statc bykes is moving fast");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		First_Interface.runbyke();
}
}

	 