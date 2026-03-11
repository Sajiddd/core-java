package inheritance;

/*
 * constructor chaining.
 * calling all the constructors.
 * 
 * note: super() and this() should always be the first statement in constructors.
 */
class A1
{
	A1()
	{
		System.out.println(" No arg A1 Constructor ");
	}
	
	A1(int i)
	{
		this();
		System.out.println(" parameterized A2 constructor ");
	}
}

class B1 extends A1
{
	B1()
	{
		this(10);
		System.out.println(" No arg B1 constructor");
	}
	
	B1(int j)
	{
		super(20);
		System.out.println(" parameterized B2 constructor");
	}
	
}
public class Demo8 
{
	public static void main(String[] args) 
	{
		B1 b1=new B1();
	}
}
