package basicsP2;

public class Demo3 
{
	public static void main(String[] args) 
	{
		/*control transfer statements
		 * break, continue.
		 * break: break is used to break the loop, breaks the current for loop.
		 * continue: skips the current iteration and continues to execute next iteration.
		 */
		System.out.println("Break Example: breaking the for loop at 5th iteration");
		for(int i=1;i<=10;i++)
		{
			if(i==5)
			{
				break;
				//System.out.println(); dont write any code below break, it becomes unreachable code.
			}
			System.out.println(i);
		}
		System.out.println("outer for loop.");
		System.out.println("--------------------------------");
		
		//continue statement
		System.out.println("Example for Continue Statement");
		
		for(int j=1;j<=10;j++)
		{
			if(j==6 || j==7)//6th and 7th iteration is skipped and continued executing next iteration.
			{
				continue;
			}
			System.out.println(j);
		}
		System.out.println("--------------------------------");
		
		System.out.println("skips the group or range of iterations from 5 to 9");
		for(int k=1;k<=10;k++)
		{
			if(k>=5 && k<=9)//skips the group or range of iterations from 5 to 9. 
			{
				continue;
			}
			System.out.println(k);
		}
		
		
		
		
		
		
		
		
		
	}
}
