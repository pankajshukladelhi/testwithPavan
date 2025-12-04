package pavan_java;

public class ReverseAString {

	public static void main(String[] args) {
		
		String str="madum";
		String rev="";
		
		System.out.println("Actual string is:"+str);
		int len =str.length();
		
		for(int i=len-1;i>=0;i--) 
			{
			rev=rev+str.charAt(i);
			}		
			/*           /////////Palandrom
			if(rev!=str) 
			{
				System.out.println("String is not palandrom");
			}
			else 
			{
				System.out.println("String is palandrom");
			}  */
		
		System.out.println("Reverse string is:"+rev);

	}

}
