package methods;


class D
{
	//method that adds first name and last name and returns full name.
	
	static String s1(String firstName,String lastName)
	{
		String name=firstName+lastName;//String concatenation.
		return name;
	}
}


public class Demo4 
{
	public static void main(String[] args) 
	{
		String s=D.s1("SajidAli","Nadaf");
		System.out.println(s);
	}
}
