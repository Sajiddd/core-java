package methods;

class A
{
	/* methods:
	 * method is a group of statements which are used to perform tasks.
	 * Advantage of method is "Re usability", means we can re use methods anywhere in program.
	 * to avoid repeated line of codes.
	 * 
	 * "void" means method is not returning any value.
	 * "m1()" is a method name.
	 * method can accept different no.of arguments.
	 * 
	 * to access static variable in static method we can use directly by specifying class name,
	 * but to access non static variable in static method we should use reference variable,
	 * by creating object of the class.
	 * 
	 */
	static int i=10;
	int j=20;
	
	static void m1()
	{
		//accessing static and not static variables in method.
		
		//static variable
		System.out.println(A.i);
		
		//non static
		A a1=new A();
		System.out.println(a1.j);
		
	}
}
public class Demo1 
{
	public static void main(String[] args) 
	{
		//here we have to call the method. to execute it.
		A.m1();//its a static method so we can call it by using class name.
		
	}
}
