package basicProgramPractice;

public class Demo7 
{
	public static void main(String[] args) 
	{
		/* program to print array values in ascending order.
		 * 
		 */
		
		int[] a= {50,40,30};
		System.out.println("before sorting the array");
		for(int v:a)
		{
			System.out.println(v);
		}
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				//logic finding the largest number of array and swapping it. by using temp variable.
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}	
		}
		//printing the array.
		System.out.println("after sorting the array in ascending order.");
		for(int v:a)
		{
			System.out.println(v);
		}
	}
}
