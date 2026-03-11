package inheritance;

//single inheritance
class A
{
	int i=10;
	
	void m1()
	{
		System.out.println(i);
	}
}

class B extends A
{
	
	
}
public class Demo1 
{
		/* Inheritance:
		 * object acquiring all the properties(variables) and behaviors(methods) from other object,
		 * is called as Inheritance.
		 * real life example: child can inherit all the characteristics like eye,color, or behaviors of parent.
		 * 
		 * note: there is no inheritance concept for static, but we can have access to static members.
		 * 
		 * class has different types of inheritance in java
		 * 1. single inheritance
		 * 2. multilevel inheritance
		 * 3. hierarchical inheritance.
		 * 
		 * note: multiple inheritance of class is not allowed.
		 */
	public static void main(String[] args) 
	{
//		A a1=new A();
//		System.out.println(a1.i);
		
		B b1=new B();
		System.out.println(b1.i);
	}
}
