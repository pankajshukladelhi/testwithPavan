package pavan_java;

public class ReverseWord_String {

	public static void main(String[] args) {
		String str="I am going to hyderabad";
		String[] strWord=	str.split("\\s");
		String ReverseWord="";
	
	for(String w:strWord) {
		
		StringBuilder sb=new StringBuilder(w);
		sb.reverse();
		
		ReverseWord=ReverseWord+sb.toString()+" ";
		}
		System.out.println(ReverseWord);
	}
	
	}


