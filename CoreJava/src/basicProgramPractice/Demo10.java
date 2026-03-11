package basicProgramPractice;

public class Demo10 
{
	public static void main(String[] args) 
	{
			/*  program to swap first and last element of the array.
			 */
		
		int[] a={10,20,30,40,50};
		System.out.println("Before swapping array elements ");
		for(int v:a)
		{
			System.out.println(v);
		}
		
		int firstElement=a[0];
		int lastElement=a[a.length-1];
		
		//swap first element 10 and last element 20.
		a[a.length-1]=firstElement;
		a[0]=lastElement;
		
		System.out.println("after swapping array elements ");
		for(int v:a)
		{
			System.out.println(v);
		}
	}
}
