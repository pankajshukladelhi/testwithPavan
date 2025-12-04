package understand_interface;

public class Byke implements First_Interface {

	@Override
	public void move() {
		
		System.out.println("my bykes is moving fast");	
	}

	@Override
	public void run() {
		
		System.out.println("my bykes is running very fast");
	}
	
	
}
