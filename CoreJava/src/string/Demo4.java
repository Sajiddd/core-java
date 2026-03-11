package string;

public class Demo4 
{
	 public static void main(String[] args) 
	 {
		 /*String class methods.
		  * 
		  */
		 String name="sajidali";
		 System.out.println(name);
		 
		 int size=name.length();//returns the length of the String 
		 System.out.println(size);
		 
		 boolean res=name.startsWith("sajid");//checks the given String mathces the first letters of the String
		 System.out.println(res);
		 
		 boolean res2=name.endsWith("ali");//checks the string at the last characters 
		 System.out.println(res2);
		 
		 boolean res3=name.contains("sajida");//checks in between of the string for given matching letters.
		 System.out.println(res3);
		 
		String name2="25-12-2025";
		String res4=name2.replace('-', '/');//replaces single character of the string with given character
		System.out.println(res4);// 25/12/2025
		
		String res5=name2.replaceAll("-", "**");//replaces string characters with the given string characters.
		System.out.println(res5);//25**12**2025
		
		String name3="saajidalinadaf";//splits the string with the given string character
		String[] res6 = name3.split("a");
		//printing the String Array
		for(String v:res6)
		{
			System.out.println(v);
		}
		System.out.println("------------");
		
		
		char c=name.charAt(0);
		System.out.println(c);
		
		for(int i=0;i<name.length();i++)
		{
			char c1=name.charAt(i);
			System.out.println(c1);
		}
		
		System.out.println("------------");
		//printing string in reverse order
		int len=name.length();
		System.out.println("size of String is "+len);
		for(int i=len-1;i>=0;i--)
		{
			char c2=name.charAt(i);
			System.out.print(c2);
		}
		
		System.out.println();
		System.out.println(" ============= ");
		
		char[] res7 = name.toCharArray();//returns all the string characters as single character array.
		for(char v:res7)
		{
			System.out.println(v);
		}
		
		boolean res8=name.isEmpty();
		System.out.println(res8);//returns false
		
		String s="";
		System.out.println(s.isEmpty());//true, zero length is called as Empty string.
		String s1=" ";
		System.out.println(s1.isEmpty());//false
		
		System.out.println("============");
		System.out.println(s.isBlank());//
		System.out.println(s1.isBlank());//checks for white space characters.
		/* length is not zero it has white space characters,
		 *  checks for white space characters, 
		 *  if it has no characters but has only white space characters 
		 *  then it considers it as blank. 
		 */
	}
}
