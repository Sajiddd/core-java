package interFace;
/*
 * interview question 
  * inside the abstract class can we have final method?
  * Ans : Yes, but we cannot override it. but other classes can inherit that final method 
  * present in abstract class.
 */

abstract class A
{
//	static final void m1()
//	{
//		System.out.println("final method of abstract class.");
//	}
	final void m1()
	{
		System.out.println("final method of abstract class.");
	}
}

class B extends A
{
	
}
public class Demo1
{
	public static void main(String[] args) {
		
		B b1=new B();
		b1.m1();
		
		/* we can't create the object of abstract class,
		 * only way to access this method is to make it as static method 
		 * and call it by using class name. A.m1();
		 * or 
		 * inherit this method to different non abstract class 
		 * and from their we can access it by creating object of it. 
		 */
	}
	
}
