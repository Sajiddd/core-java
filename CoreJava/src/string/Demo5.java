package string;

public class Demo5 
{
	public static void main(String[] args)
	{
		/*comparing two Strings.
		 * 
		 * when we use "==" operator to compare two Strings,
		 * then this operator compares the address of the string.
		 * it will not compare the content of the String object.
		 * 
		 * correct way to compare two strings:
		 * to compare the content of the String object
		 * we should use ".equals" method of string class.
		 * 
		 */
		String name1="sajid";
		String name2="sajid";
		String name3=new String("sajid");
		System.out.println(name1==name2);//true
		System.out.println(name1==name3);//false
		
		System.out.println(name1.equals(name3));//true.
		
	}
}
