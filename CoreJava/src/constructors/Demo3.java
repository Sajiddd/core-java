package constructors;

class Students
{
	String name;
}

public class Demo3
{

	public static void main(String[] args) 
	{
		
		Students s1=new Students();
		s1.name="Sajid";
		System.out.println(s1.name);
		
		Students s2=new Students();
		s2.name="Srk";
		System.out.println(s2.name);
		
		Students s3=new Students();
		s3.name="Dhoni";
		System.out.println(s3.name);

		/* assume there are 100s of students  
		 * for adding new students details, every time we have to create an object of a each student
		 * and initialize  his name, creating object and initializing student names
		 * i.e initializing non static variables is not feasible solution 
		 * so because of this we use constructors to initialize the non static members during object creation only. 
		 * 
		 */
	}

}
