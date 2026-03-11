package methods;

class H
{
	/*example of variable argument. variable argument means we can send n number of arguments 
	 * method which accepts or receives variable arguments,
	 * example String... or int...  
	 * 
	 * String... a -->this creates a String array with no size, size is based on no.of arguments we send to it.
	 * 
	 * m1();
	 * m2("sajid");
	 * m3("sajid","ali");
	 * m4("sajid","ali","nadaf");
	 * 
	 * all of the above method signatures will match to String... a method.
	 * means n number of arguments can match with String... a args.
	 */
	static String[] m2(String[] a)//mandatory argument method.
	{
		System.out.println("number of elements in array "+ a.length);
		return a;
		
	}
	
	static String[] m1(String... a)
	{
		return a;
	}
}
public class Demo8 
{
	public static void main(String[] args) 
	{
		String[] a= {"sajid","ali"};
		//calling the method.
		String[] v=H.m2(a);
		for(String s:v)
		{
			System.out.println(s);
		}
		
		String[] v1=H.m1("sajid","ali","Nadaf");
		for(int i=0;i<v1.length;i++)
		{
			System.out.println(v1[i]);
		}
	}
}
