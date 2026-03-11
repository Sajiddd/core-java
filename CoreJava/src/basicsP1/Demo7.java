package basicsP1;

public class Demo7 
{
	public static void main(String[] args)
	{
		//control transfer statements --> break, Continue.
		//use of break statement 
		for(int i=1;i<=10;i++)
		{
			if(i==5)
			{
				break;//breaks the control and control comes out of the current for loop.
						//anything written after the break statement is not executed it becomes unreachable code.
			}
			System.out.println(i);
		}
		
		System.out.println("================");
		
		//example for Continue statement
		System.out.println("example for Continue statement");
		for(int j=1;j<=10;j++)
		{
			if(j==5)
			{
				continue; //particular iteration "5" is skipped and control skips to next iteration.
			}
			System.out.println(j);
		}
		
		System.out.println("================");
		
		for(int k=1;k<=10;k++)
		{
			if(k==5 || k==7)
			{
				continue; //particular iteration "5" and "7" are skipped and control skips to next iteration.
			}
			System.out.println(k);
		}
		
		System.out.println("================");
		
		for(int x=1;x<=10;x++)
		{
			if(x==5 && x==7) //when we use && logical operator,
							//control skips that particular range of iterations mentioned in the condition.
			{
				continue; //particular iteration range from "5" to "7" are skipped and control skips to next iteration.
			}
			System.out.println(x);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
