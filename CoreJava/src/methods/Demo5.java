package methods;


class E
{
	//method that adds first name and pin and person returns details.
	
	static String s1(String firstName,int i)
	{
		//adding string and int type, concatenation will return as String.
		//anything that adds with String will be a String.
		String name=firstName+i;//String concatenation.
		return name;
	}
}

public class Demo5 
{
	public static void main(String[] args) 
	{
		String s=E.s1("SajidAli",591307);
		System.out.println(s);
	}
}
