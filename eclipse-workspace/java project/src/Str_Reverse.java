import java.util.Scanner;

public class Str_Reverse {

	
		    public static void main(String[] args) {
		    System.out.println("Enter Name:");
		    
	        Scanner sc = new Scanner(System.in);
	        String str = sc.next();
	        
		   
	        StringBuffer sb= new StringBuffer(str);
	        StringBuffer rev= sb.reverse();
	        
	        System.out.println("Hello, World!:" +rev);
		    }
	
}
