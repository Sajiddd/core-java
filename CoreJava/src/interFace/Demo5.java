package interFace;
/* when interviewer asks is interface 100% abstract?
 * Answer: yes until java 1.7 version,
 * from java 1.8 version java people gave the flexibility in interface 
 * to have the following types of methods.
 * types of methods allowed in interface after 1.8 java version.
 * 1. abstract methods 
 * 2. concrete methods we should use "default" keyword to create it.
 * 3. public static methods and private static methods.
 * 4. private non static methods.
 */

interface A3
{
	void m1();
	
	//concrete methods we should use "default" keyword to create it.
	default void m2()
	{
		System.out.println("concrete method of interface");
	}
	
	public static void m3()
	{
		System.out.println("static method of interface");
		m4();
	}
	
	private static void m4()
	{
		System.out.println("private non static method of interface");
		System.out.println("we can create non static methods with only private keyword");
		System.out.println("only private non static methods are allowed in interface");
		System.out.println("only non static methods not allowed in interface ");
	}
}
class B3 implements A3
{

	@Override
	public void m1() {
		System.out.println("overriding method");
		
	}
	
}
public class Demo5 
{
	public static void main(String[] args) {
		
		B3 b3=new B3();
		b3.m1();
		b3.m2();
			
	}
	
}
