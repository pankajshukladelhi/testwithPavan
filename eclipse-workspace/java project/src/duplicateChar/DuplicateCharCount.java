package duplicateChar;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DuplicateCharCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="langalnnn";
		
		//str.chars().forEach(i->System.out.println(i) );
		//System.out.println();
		
		//str.chars().mapToObj(i -> (char)i).forEach(i->System.out.println(i));
		//System.out.println();
		
		str.chars().mapToObj(i ->(char)i).collect(Collectors.groupingBy(i->i,Collectors.counting())).forEach(
				(k,v) -> System.out.println(k+"->"+v));
		
		
		
		
		
		//char str1[]=str.toCharArray();		
		//Set duplicateCharSet=new HashSet();	
		//Set<String> resultSet=Arrays.stream()..filter(i->!duplicateCharSet.add(i)).collect(Collectors.toSet());	
		//System.out.println(resultSet);
		
		
	
		
		


	}

}
