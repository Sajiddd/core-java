package constructors;

class A1
{
	/* non static blocks are used to initialize non static final variables 
	 * we can also initialize static variables in non static blocks,
	 * we can have multiple non static blocks in a class, execution order will be from top to bottom.
	 * non static blocks are executed whenever we create the object of class.
	 * non static blocks are executed before the constructors.
	 * 
	 */
	
	final int i=10;
	final int j;
	
	static int k;
	int l;
	
	//we can initialize both static and non static final variables in non static block.
	//non static blocks
	{
		System.out.println("Non static block1 of class A1");
		j=20;
		k=30;
		System.out.println(k);
	}
	
	//we can have multiple non static blocks.
	{
		System.out.println("Non static block2 of class A1");
	}
	
	static
	{
		//l=40;//we cannot initialize non static variables in static block.
		System.out.println("static block");
	}
	
	A1()
	{
		System.out.println("Hi this is A1 class constructor.");
	}
}
public class Demo8 {
	
	public static void main(String[] args) {
		
		A1 a=new A1();
		
	}
}
