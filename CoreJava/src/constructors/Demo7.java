package constructors;

class Employee
{
	/*When the Global variable name and local variable name is same,
	 * then in order to access the Global variable use "this" keyword.
	 * 
	 * "this" is a keyword which holds the address of the current object.
	 * 
	 */
	int empId1;
	String empName;
	
	
	Employee(String empName)
	{
		this.empName=empName;
	}
	
	Employee(String empName, int empId1)
	{
		this.empName=empName;
		this.empId1=empId1;
	}
}
public class Demo7 
{
	int i=10;//global variable.
	
	public static void main(String[] args) {
		/*whenever the name of global variable and local variable is same in a class,
		 * then local variable gets the first preference.
		 */
		int i=10;//local variable.
		System.out.println("Local variable: "+i);
		
		Employee e1=new Employee("Sajid");
		System.out.println(e1.empName);
		
		Employee e2=new Employee("srk",222);
		System.out.println(e2.empId1);
		System.out.println(e2.empName);
		
	}
}
