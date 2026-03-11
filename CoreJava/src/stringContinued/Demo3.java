package stringContinued;

public class Demo3
{
	public static void main(String[] args) 
	{
		//wap to print each letter of the String in opposite case. convert A to a, or a to A.
		//Given String
		
		String name="SajidAli";
		//converting String to char array to iterate through each letter of the String.
		char[] ch=name.toCharArray();
		for(char c:ch)
		{
			String temp=""+c;
			String lc=temp.toLowerCase();
			if(temp.equals(lc))
			{
				System.out.print(lc.toUpperCase());
			}
			else
			{
				System.out.print(lc.toLowerCase());
			}
		}
	}
}
