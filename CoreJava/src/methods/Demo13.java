package methods;

class M
{
	/*
	 * method that returns the sum of given number.
	 * assume that given number is 4, then out put should be 4+3+2+1=10.
	 */
	static int sumOfGivenNumber(int n)
	{
		System.out.println("method that returns the sum of given number");
		int res=0;
		for(int i=n;i>=1;i--)
		{
			if(i==1)
			{
				System.out.print(i+"=");
			}
			else
			{
				System.out.print(i+"+");
			}
			
			res=res+i;
		}
		return res;
	}
}
public class Demo13 
{
	public static void main(String[] args) 
	{
		//calling the method.
		int v=M.sumOfGivenNumber(4);
		System.out.println(v);
	}
}
