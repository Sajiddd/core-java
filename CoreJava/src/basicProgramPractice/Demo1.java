package basicProgramPractice;

public class Demo1 
{
	public static void main(String[] args) 
	{
			/*program to print the number exists in array or not.
			 * 
			 */
		
		//creating array
		int[] a= {10,20,30,40};
		int num=40;
		String msg=num+" not found ";;
		
		//printing the array.
		for(int v:a)
		{
			//matching the given number with array and printing msg found.
			if(num==v)
			{
				msg=num+" found ";
				break;
			}
		}
		System.out.println(msg);
	}
}
