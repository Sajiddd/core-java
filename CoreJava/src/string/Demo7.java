package string;

public class Demo7 
{
	public static void main(String[] args) 
	{
		//print the given string vertically.
		String name="sajid";
		//first we have to convert String letters into single characters and store it in array.
//		char[] ch=name.toCharArray();
//		for(int i=0;i<name.length();i++)
//		{
//			System.out.println(ch[i]);
//		}
		
		for(int i=0;i<name.length();i++)
		{
			System.out.println(name.charAt(i));
		}
		System.out.println("======================");
		for(char ch:name.toCharArray())
		{
			System.out.println(ch);
		}
		
		System.out.println("==============");
		
		
		StringBuffer b1=new StringBuffer("sajid");
		//converting string buffer to string.
		String s1=b1.toString();
		System.out.println(b1);
		System.out.println(s1);
		
		//converting string to string buffer
		String name2="ali";
		StringBuffer b2=new StringBuffer(name2);
		System.out.println(b2);
		
		
		
		
		
		
		
		
	}
}
