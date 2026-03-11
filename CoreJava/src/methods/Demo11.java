package methods;

class K
{
	/*method overloading:
	 * method with same name and different argument list is called as Method overloading.
	 * println method is the best example of method overloading. 
	 * 
	 */
	
	static void printMessage(int n)
	{
		System.out.println(n);
	}
	
	static void printMessage(String s)
	{
		System.out.println(s);
	}
	
	static void printMessage(boolean b)
	{
		System.out.println(b);
	}
}
public class Demo11 
{
	public static void main(String[] args) 
	{
		K.printMessage(10);
		K.printMessage("sajid");
		K.printMessage(true);
	}
}
