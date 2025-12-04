package pavan_java;

public class RemoveSpecialCharactersFromString {

	public static void main(String[] args) 
	{
		
		String str="PANKAJ 123 @^%$^%SHUKLA$@^&$ sdfsds 234sdf";
		
		String s=str.replaceAll("[^a-zA-Z]", " ");
		//String s=str.replaceAll("[\\s]", " "); // to remove all spaces from a string
		
		System.out.println(s);

	}

}
