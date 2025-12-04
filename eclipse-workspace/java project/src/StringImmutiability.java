
public class StringImmutiability {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name="capgemini";
		String secondName="capgemini";
		
		
		String strName=new String("capgemini");
		String strName2=new String("capgemini");
		
		
		System.out.println(name==secondName);
		System.out.println(strName2.equals(secondName));	
}

}
