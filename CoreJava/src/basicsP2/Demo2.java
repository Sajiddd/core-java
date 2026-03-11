package basicsP2;

public class Demo2 
{
	public static void main(String[] args) 
	{
		//while loop, when we don't know the number of iterations we go with while loop
		//default condition of while is true.
		//if the condition is true then only the while loop body is executed.
		
		int i=1;
		while(i<=10)
		{
			System.out.println(i++);
		}
		
		System.out.println("printing in descending order reverse while loop");
		
		int j=10;
		while(j>=1)
		{
			System.out.println(j--);
		}	
	}
}
