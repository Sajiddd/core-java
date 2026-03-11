package encapsulation;

class Student
{
	private String name;
	private int rollNo;
	
	Student(String name,int rollNo)
	{
		this.name=name;
		this.rollNo=rollNo;
	}
	
	void getValue()
	{
		System.out.println("Student Details ");
		System.out.println("Student Name: "+name);
		System.out.println("Student RollNo: "+rollNo);
	}
}
public class Demo4 
{
	public static void main(String[] args) 
	{
		Student s1=new Student("Sajid ",67);
		s1.getValue();
	}
}
