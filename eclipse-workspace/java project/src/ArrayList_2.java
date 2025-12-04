import java.util.Arrays;
import java.util.List;

public class ArrayList_2 {

	public static void main(String[] args) {
		
		String student[]= {"panaj","pavi","virat","vineeta"};
		
		
		
		List<String> stu=Arrays.asList(student);
		//List<String> str= Arrays.asList("pankaj","sandeep","santosh","mukesh");
		
		
		for(String i: stu)
		System.out.println(i);
		
		//for(String i: str)
			//System.out.println(i);
			
			
	}
			
	
}
