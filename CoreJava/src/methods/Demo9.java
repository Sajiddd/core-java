package methods;

class I
{
	/* example: method with mandatory argument and optional String... a argument.
	 * 
	 * Note: Variable Argument should be the last parameter of the method. or else it will throw error.
	 * because all the values we sending is taken by the variable argument, so the next parameter of the
	 * method will not get the values.
	 */
	
	static void m1(String... a)
	{
		System.out.println(" array size is "+a.length);
		for(String s:a)
		{
			System.out.println(s);
		}
	}
	
	static void m2(int n,String... a)//variable argument as the last parameter is allowed.
	{
		System.out.println(" array size is "+a.length);//prints the size of the array.
		for(String s:a)
		{
			System.out.println(s);
		}
	}
	//this method argument syntax is not allowed because variable argument should be the last parameter in the method.
//	static void m3(String... s,int m)
//	{
//		
//	}
}
public class Demo9 
{
	public static void main(String[] args) 
	{
		//calling the method which accepts variable argument.
		I.m1("sajid","ali","nadaf");
		
		//calling the second method.
		I.m2(10,"sajid","ali");
	}

}
