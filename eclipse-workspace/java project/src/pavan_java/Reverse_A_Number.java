package pavan_java;

public class Reverse_A_Number {

	public static void main(String[] args) {
		
		int num = 1234;
		int rev=0;
		
		System.out.println("Actual No is:" +num);
		
		while(num!=0) 
		{
			rev=rev*10+num%10;
			num=num/10;
		}
		
		System.out.println("Reverse no of actual no. is:" +rev);
	}

}
