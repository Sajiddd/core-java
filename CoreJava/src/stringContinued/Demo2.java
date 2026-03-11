package stringContinued;

public class Demo2
{
	public static void main(String[] args) 
	{
		//wap to print each letter of the String in opposite case. convert A to a, or a to A.
		//Given String
		
		//printing ascii values of A:65 Z:90, a:97 z:122
//		char ch='Z';
//		int i=(int)ch;
//		System.out.println(i);
		
		String name="SajidAli";
		char[] charArr=name.toCharArray();
		
		for(char ch:charArr)
		{
			if(ch>='A' && ch<='Z')
			{
				int i=ch;//auto widening
				i+=32;
				ch=(char)i;
				System.out.print(ch);
			}
			else if(ch>='a' && ch<='z')
			{
				int i=ch;
				i-=32;
				ch=(char)i;
				System.out.print(ch);
			}
		}
	}
}
