package stringContinued;

public class Demo6 
{
	public static void main(String[] args)
	{
//		//program to check whether the string is palindrome or not.
//		String name="dad";
//		StringBuffer s1=new StringBuffer("dad");
//		/* we have to compare the two strings
//		 * name is string type and s1 is String buffer type
//		 * so we can't compare two different data types 
//		 * we must convert string buffer type to string type 
//		 * and then compare the two strings which are of same data type.
//		 * 
//		 * use toString() method to convert String buffer to String type. 
//		 */
//		String convertedString = s1.reverse().toString();
//		if(name.equals(convertedString))
//		{
//			System.out.println("String is palindrome");
//		}
//		else
//		{
//			System.out.println("String is not palindrome");
//		}
		
		String name="mom";
		
		char[] ch=name.toCharArray();
		String s1="";
		for(int i=ch.length-1;i>=0;i--)
		{
			//reversed each letter and converted it top string, to compare two strings.
			s1=s1+ch[i];
			
		}
		if(s1.equals(name))
		{
			System.out.println("String is palindrome");
		}
		else
		{
			System.out.println("String is not a palindrome");
		}
		
		
	}
}
