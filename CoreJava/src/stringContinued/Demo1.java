package stringContinued;

public class Demo1 
{
	public static void main(String[] args) 
	{
		//write a program to convert given string if it is lower case then convert to upper case.
		
		//Given String
		String name1="SAJID";
		String name2=name1.toLowerCase();
		if(name1.equals(name2))
		{
			System.out.println(name1.toUpperCase());
		}
		else
		{
			System.out.println(name1.toLowerCase());
		}
		
	}
}
