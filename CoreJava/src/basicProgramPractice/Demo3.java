package basicProgramPractice;

public class Demo3 
{
	public static void main(String[] args) 
	{
		/*program to print the number exists in array or not. and print its index.
		 * and if their are any duplicates find the no.of duplicates in array.
		 * or find the second occurrence. 
		 */
		
		int[] a= {10,20,30,40,40,50};
		int num=40;
		String msg="not found";
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==num)
			{
				msg="number found "+" its index is "+i;
				count++;
			}
		}
		System.out.println(msg+" number of occurrence "+count);
	}
}
