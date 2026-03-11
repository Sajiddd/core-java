package basicProgramPractice;

public class Demo2 
{
	public static void main(String[] args) 
	{
		/*program to print the number exists in array or not. and print its index. 
		 */
		
		int[] a= {10,20,30,40};
		int num=40;
		String msg="not found";
		
		for(int i=0;i<a.length;i++)
		{
			if(num==a[i])
			{
				msg="found "+"its index is "+i;
			}
		}
		System.out.println(msg);
	}
}
