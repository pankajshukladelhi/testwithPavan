package pavan_java;

public class CountNumberOfDigits_in_A_Number {

	public static void main(String[] args) {
		
		
		int num= 1234567;
		
		int count=0;
		
		/*String str= String.valueOf(num);
		
		int len=str.length();
		
		System.out.println(len); */
		
		while(num>0) {
				num=num/10;
				count++;	
		}
		System.out.println(count);	
	}
}
