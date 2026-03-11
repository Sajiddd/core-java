package methods;

class N
{
	/* method that returns the multiple table of the given number.
	 * 
	 */	
	
//	static String multipleTableOf(int n)
//	{
//		String result="";
//		for(int i=n; i<=n; i++)
//		{
//			for(int j=1;j<=10;j++)
//			{
//				//System.out.println(i+"x"+j+"="+i*j);
//				result=i+"x"+j+"="+i*j;
//			}
//			System.out.println();
//		}
//		return result;
//	}
	
	static String m1(int n)
	{
		String result="";
		for(int i=1;i<=10;i++)
		{
			result=result+n+" X "+i+" = "+(n*i)+"\n";
		}
		return result;
	}
}

public class Demo14 
{
	public static void main(String[] args) 
	{
		String s=N.m1(5);
		System.out.println(s);
		
		
	}
}
