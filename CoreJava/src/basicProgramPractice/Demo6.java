package basicProgramPractice;

public class Demo6 {
	
	public static void main(String[] args) 
	{
		//printing the largest number in the array containing both positive and negative numbers.
		
		/*
		 * logic: assuming 1st array element as an largest and comparing it with other elements of the array,
		 * and updating the new largest element of the array to the largest number  
		 */
		
		int[] a= {-10,-20,-5,-40,-90,-6,-7};
		int largestNumber=a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>largestNumber)
			{
				largestNumber=a[i];
			}
		}
		System.out.println(largestNumber);
		
	}
}
