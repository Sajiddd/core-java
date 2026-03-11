package basicsP1;

public class Demo3 
{
	public static void main(String[] args) 
	{
		/* int is data type where we store whole number integer type data.
		 * "a" is a variable, where we store data to reuse it later.
		 * a=10; is called initialization,
		 *  System.out.println(a); is called as utilization.
		 *  in java before using any variable we should declare it first.
		 */
		int a;//declaration
		a=10; //initialization
		System.out.println(a); //utilization.
		
		/*
		 *  final variable, once value is initialized we cannot change, 
		 *  assignment is not allowed, means initialization on second time onwards is not allowed.
		 *  we use final variable when we don't want to change the value. 
		 */
		
		final int i=20; //initialization
		System.out.println(i);
		// i=30; //Assignment not allowed because it is final variable.
		
	}
	
}
