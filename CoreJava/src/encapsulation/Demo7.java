package encapsulation;
/* create a TokenNumber class which gives next token number whenever we access it,
 * note: token number starts from 1, and we can't change it.
 * 
 */
class Token
{
	private int tokenNumber=1;
	
	public int getTokenNumber()
	{
		System.out.println("your TockenNumber is: "+tokenNumber);
		return tokenNumber++;
	}
}
public class Demo7 
{
	public static void main(String[] args) 
	{
		Token tn=new Token();
		
		tn.getTokenNumber();
		tn.getTokenNumber();
		tn.getTokenNumber();
		
	}
	
}
