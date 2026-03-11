package collection;
import java.util.ArrayList;
import java.util.Comparator;

class SortByID implements Comparator<Employee>
{
	@Override
	public int compare(Employee e1, Employee e2) 
	{
		Integer i1=e1.id;
		Integer i2=e2.id;
		return i1.compareTo(i2);
	}
	
}
class Employee
{
	int id;
	String name;
	
	Employee(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	
	/* to print our content of our own class,
	 * then we should override toString() method of object class.
	 * because internally SOP calls toString() method present in object class
	 * which is the super most class in java. 
	 * before toString() method present in object class returns address of the class object,
	 * now we should override it to print the content of the class object.
	 */
	
	public String toString()
	{
		return id+"-"+name;
	}
	
}
public class Demo8 
{
	public static void main(String[] args) 
	{
		//creating the objects of employee
		Employee e1=new Employee(1,"sajid");
		System.out.println(e1);//this will print the address of the object.
		Employee e2=new Employee(2,"arjun");
		System.out.println(e2);
		Employee e3=new Employee(3,"sharma");
		System.out.println(e3);
		//adding our own created objects to array list.
		ArrayList<Employee> empNames=new ArrayList<Employee>();
		empNames.add(e1);
		empNames.add(e2);
		empNames.add(e3);
		System.out.println(empNames);
		
		SortByID sbid=new SortByID();
		
		empNames.sort(sbid);
		System.out.println(empNames);
	}
}
