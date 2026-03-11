package classAndObject;

public class Demo4 
{
	static
	{
		System.out.println("static block");
	}
	public static void main(String[] args)
	{
		/* execution order of static blocks and main method.
		 * Interview question: are static blocks executed before main method?
		 * Answer: Depends.
		 * 1.if the static blocks and the main method are present in same class,
		 * then static blocks are executed first and then main method.
		 * Reason: class loader will load the class in stack, 
		 * static blocks are executed automatically as soon as the class is loaded into the stack.
		 * if all the static blocks are executed. then only we say class is completely loaded into the stack.
		 * after this the main method will executed.
		 * 
		 * 2.if they are present in a different classes 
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
		 */
		System.out.println("main method");

	}

}
