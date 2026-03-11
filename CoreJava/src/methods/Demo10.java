package methods;

class J
{
	static int getFactorial(int n)
	{
		System.out.println(" method that returns the factorial of a given number.");
		int res=1;
		for(int i=n;i>=1;i--)
		{
			res=res*i;
			if(i==1)
			{
				System.out.print(i+"=");
			}
			else
			{
				System.out.print(i+"*");
			}
			
		}
		return res;
	
	}
}

public class Demo10 
{
	public static void main(String[] args) 
	{
		int v=J.getFactorial(3);
		System.out.println(v);
	}
	
}
