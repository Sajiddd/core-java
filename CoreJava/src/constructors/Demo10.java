package constructors;


class MySchool
{
	String name;
	int count=0;
	
	MySchool(String name)
	{
		this.name=name;
		count++;
	}
	
}
public class Demo10 {
	
	public static void main(String[] args) {
		
		/* interview frequently asked question:
		 * create multiple objects of a class and count the no.of objects.
		 * 
		 * lets assume School as a class and no.of students as objects count the no.of students.
		 */
		
		//student 1 object 1
		MySchool s1=new MySchool("sajid");
		System.out.println(s1.name);
		System.out.println(s1.count);
		
		//student 2 object 2
		MySchool s2=new MySchool("srk");
		System.out.println(s2.name);
		System.out.println(s2.count);
	}
}
