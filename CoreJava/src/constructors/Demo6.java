package constructors;


class Hospital
{
	int babyId1;
	String babyName1;
	
	Hospital()
	{
		babyId1=67;
		 babyName1="Sajid";
	}
	
	Hospital(String babyName)
	{
		babyName1=babyName;
	}
	
	Hospital(String babyName, int babyId)
	{
		babyName1=babyName;
		babyId1=babyId;
	}
}
public class Demo6 
{
	
	public static void main(String[] args) {
		
			Hospital h1=new Hospital();
			System.out.println(h1.babyId1);
			System.out.println(h1.babyName1);
			
			Hospital h2=new Hospital("SajidALi");
		    System.out.println(h2.babyName1);
		    
		    Hospital h3=new Hospital("Srk",222);
		    System.out.println(h3.babyName1);
		    System.out.println(h3.babyId1);
		
	}
}
