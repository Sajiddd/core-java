package basicProgramPractice;

public class Demo8 
{
	public static void main(String[] args) 
	{
			/* swapping the two numbers without temporary variable.
			 * hint: by adding two numbers and subtracting two numbers.
			 * 
			 */
		int i=10;
		int j=20;
		System.out.println("before swapping i value = "+i);
		System.out.println("before swapping j value = "+j);
		
		//swapping the numbers without temp variable.
		i=i+j;//i=30
		j=i-j;//j=10
		i=i-j;//i=20
		
		System.out.println("===========================");
		
		System.out.println("after swapping i value = "+i);
		System.out.println("after swapping j value = "+j);
		
		
	}
}
