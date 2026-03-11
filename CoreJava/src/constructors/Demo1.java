package constructors;

class A
{
	int i=10;
	//constructor.
	A()
	{
		System.out.println("user defined constructor.");
	}
}


public class Demo1 
{
	/* Constructors:
	 * 1.constructors are used to initialize non static members of the class.
	 * 2.constructors name should be exactly same as class name,
	 * 3.if we don't write any constructor then compiler will write the constructor this is called as default constructor.
	 * 4.it not mandatory to write constructor in class.
	 * 5.if we write any constructor then it is called as user  defined constructor,
	 * 6.a constructor can accept the input
	 * 7.constructors should not have same arguments list.
	 * 
	 * 
	 * Execution flow when we call the constructor:
	 * when we call the constructor control goes to the matching argument constructor
	 * and executes it, and then the control comes back to the Assignment "=" operator,
	 * and then the address of the constructor is assigned to the reference variable a1. 
	 */
	
	public static void main(String[] args) 
	{
		A a1=new A();//A() is calling the constructor.
		System.out.println(a1.i);
	}
}
