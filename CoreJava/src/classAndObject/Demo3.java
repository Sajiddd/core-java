package classAndObject;


class B
{
	/* static blocks: are stored in static pool,
	 * are executed Automatically as soon as the class loads, no need to call explicitly to execute it.
	 * static blocks are executes only once.
	 * if we create multiple objects of the class still static blocks are executed only once.  
	 * 
	 * if their are multiple static blocks then the order of execution is top to bottom.
	 */
	
	static
	{
		System.out.println("hi this is static block 2");
	}
	static
	{
		
		System.out.println("hi this is static block 1");
	}
		static int i=10;
		int j=20;
}
public class Demo3 
{
	public static void main(String[] args)
	{
		System.out.println("hi this is main method.");
		/*
		 * class is loaded in the sense loaded from hard disk to stack where execution happens.
		 * class is loaded into the stack in two ways 
		 * 1. by directly accessing static member of the class or 
		 * 2. by creating the object of the class.
		 * 
		 */
		//System.out.println(B.i);//class is loaded by directly accessing static member of the class
		
		//class is loaded,  by creating the object of the class.
		B b1=new B();
		System.out.println(b1.j);
		
	}
}
