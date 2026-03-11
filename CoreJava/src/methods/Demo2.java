package methods;

class B
{
	/* return keyword
	 * return is a keyword which is used to return specific value in the method.
	 * 
	 * specifying return statement in method is not mandatory.
	 * 
	 * if we use return statement in method then, specifying method's return type is mandatory.
	 * 
	 */
	
//	static void s1(int i,int j)
//	{
//		int res=i+j;
//		System.out.println(res);//either we can print the result through SOP statement or we can return it through method. 
//	}
	
	//or we can return the value through method. 
	static int s1(int i,int j)
	{
		int res=i+j;
		return res;
	}
}
public class Demo2
{
	public static void main(String[] args) 
	{
		//calling static the method. and receiving the value returned by the method.
		int v=B.s1(10, 20);
		System.out.println(v);
	}
}
