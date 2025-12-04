package pavan_java;

public class CountNumberOfEVENandODD {

	public static void main(String[] args) {
		int num=1234567;
		
		
		int EvenNo=0;
		int OddNo=0;
		
		while(num>0) {
			
			int rem=num%10;
			
			if(rem%2==0) {
				
				EvenNo++;
			}else {
		
			OddNo++;
		}
		num=num/10;
	}
System.out.println(EvenNo);
System.out.println(OddNo);
}
}