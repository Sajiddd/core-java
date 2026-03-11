package classAndObject;

public class Demo7
{
	static int i=10;
	
	public static void main(String[] args)
	{
		System.out.println(i);
		/*here i can access directly static member of the class
		 * because static variable and main method are present in same class.
		 * main method is also static so both main method and static variable are present in static pool.
		 * so because of this advantage we can directly access static variable without specifying class name.
		 */
	}
}
