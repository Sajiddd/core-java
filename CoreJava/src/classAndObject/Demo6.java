package classAndObject;

class D
{
	/*for final variable their is no default value, and initialization is mandatory.
	 * where we can initialize final static variable?
	 * A: at the time of declaration. or inside static block.
	 * 
	 * Q: why static blocks are used?
	 * A: static blocks are used to initialize static members or to create a single copy.
	 */
	
	static final int i=20;//initialization static final variable at the time of declaration
	
	static final int j;
	static
	{
		j=40;//initialization of static final variable inside static block.
	}
	
}
public class Demo6
{
	
	public static void main(String[] args)
	{
		System.out.println("main method");
		System.out.println(D.i);
		System.out.println(D.j);
	
	}
}
