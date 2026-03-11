package constructors;

class Student
{
	String name;
	String city;
	
	Student()
	{
		System.out.println("No arg constructor");
		name="sajidali";
		city="Gokak";
	}
	
	Student(String n)
	{
		System.out.println("single arg constructor");
		name=n;
	}
	
	Student(String s,String c)
	{
		name=s;
		city=c;
	}
}
public class Demo4 
{
	public static void main(String[] args) 
	{
		Student s=new Student();
		System.out.println(s.name);
		System.out.println(s.city);
		
		Student s1=new Student("Sajid");//calling single parameterized constructor.
		System.out.println(s1.name);
		
		Student s2=new Student("sajid","Gokak");//calling two arg or parameterized constructor.
		System.out.println(s2.name);
		System.out.println(s2.city);
		
		Student s3=new Student("srk","delhi");
		System.out.println(s3.name);
		System.out.println(s3.city);
		
		Student s4=new Student("dhoni","ranchi");
		System.out.println(s4.name);
		System.out.println(s4.city);
		
	}
}
