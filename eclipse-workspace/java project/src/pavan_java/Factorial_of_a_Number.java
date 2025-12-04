package pavan_java;

public class Factorial_of_a_Number {

	public static void main(String[] args) {
		
		int num=5;
		
		int factorial=0;
		
		for(int i=num;i<=1;i--) {
			
			factorial=factorial*i;
			
			System.out.println(factorial);
			
		}

	}

}
