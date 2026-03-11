package encapsulation;

class Aspirant
{
	private String name;
	private int rollNo;
	
	Aspirant(String name,int rollNo)
	{
		this.name=name;
		this.rollNo=rollNo;
	}
	
	public String getStudentName()
	{
		return name;
	}
	
	public int getStudentRollNumber()
	{
		return rollNo;
	}
}
public class Demo5 
{
	public static void main(String[] args) 
	{
		Aspirant a1=new Aspirant("Sajid",67);
		String name=a1.getStudentName();
		System.out.println(name);
		int rollNumber=a1.getStudentRollNumber();
		System.out.println(rollNumber);
	}
}
