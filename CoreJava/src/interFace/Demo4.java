package interFace;

abstract class A1
{
	/* if the class has all the methods as static methods under it,
	 * we never create object of that class,
	 * because we can access it directly by using class name.
	 * so in java if all the class contains only static methods,
	 * we declare that class as abstract class. to indicate that no need to create a object of it.
	 * 
	 *  
	 * when we create abstract class?
	 * Ans: 1. when at least one method of class is abstract,
	 * 		2. if the class has not implemented(overriding) all the methods of parent interface.
	 * 		3. when all the class methods are static. to indicate that no need to create object.
	 */
	static void m1()
	{
		System.out.println("static method m1.");
	}
	
	static void m2()
	{
		System.out.println("static method m2.");
	}
	
	static void m3()
	{
		System.out.println("static method m3.");
	}
}

public class Demo4 
{
	public static void main(String[] args) {
		
		A1.m1();
		A1.m2();
		A1.m3();
		
	}
}
