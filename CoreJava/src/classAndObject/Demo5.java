package classAndObject;

class C
{
	static int i=10;
	static
	{
		
		System.out.println("static block of C class");
	}
	
}
public class Demo5 
{
	/*2.if they are present in a different classes 
		 * then main method will execute first then static blocks are executed,
		 * reason: if they are present in different classes,
		 * in main method which is present in different class
		 * if we try to access the class which has static blocks under it,
		 * accessing by creating  object of that class and using its reference variable,
		 * or directly accessing the static member of the class.
		 * then these static blocks are only executed if we try to access them.
		 *  if we try to create the objects of class which has static blocks under it
		 *  then only the class loader loads the class into the stack,
		 *  and then the static blocks are automatically executed.
	 * 
	 */
	public static void main(String[] args)
	{
		System.out.println("main method");
		//loading the C class or accessing  by creating the object
		C c1=new C();
		//loading the C class by directly accessing its static member
		System.out.println(C.i);

	}

}
