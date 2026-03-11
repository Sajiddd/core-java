package exceptionHandling;

public class Demo1 
{
	public static void main(String[] args) 
	{
		try
		{
			System.out.println(10/0);
			System.out.println("hello");
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println("hi");
	}
}
