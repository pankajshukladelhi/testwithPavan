import java.util.*;
public class EmployeeDetails {
	
	
	String EmpName;
	int Empage;
	int Empsalary;
	
	public  EmployeeDetails(String Name,int age,int salary) {
		
		this.EmpName=Name;
		this.Empage=age;
		this.Empsalary=salary;
		
		System.out.println("Employee Name:" +EmpName +"  Employee Age:"  +Empage +"  Employee Salary:" +Empsalary);
	}
	

	public static void main(String[] args) {
		
		EmployeeDetails emp=  new EmployeeDetails("john",40,3000000);
		EmployeeDetails empa= new EmployeeDetails("john1",50,4000000);
		EmployeeDetails empb= new EmployeeDetails("john2",60,5000000);
		
		ArrayList lst=new ArrayList();
		lst.add(emp);
		lst.add(empa);
		lst.add(empb);
	
		
	}

}
