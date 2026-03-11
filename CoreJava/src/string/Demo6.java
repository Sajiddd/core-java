package string;

public class Demo6 
{
	public static void main(String[] args) 
	{
		/*String Buffer class.
		 * String Buffer class is used to modify the original string.
		 */
		String name="sajid";
		String name2=name.replace('s','m');
		System.out.println(name);//prints the original string.
		System.out.println(name2);//another new string object is created after modification of string.
		
	
		/*prints sajid, it prints the original string.
		 * because once the string object is created we cannot modify the original string.
		 * replace method is returning new String string with modification,
		 * it is not modifying the original string.
		 * so because of this reason we go with string buffer class,
		 * it allows us to modify the original string.
		 * 
		 * String Buffer:
		 * String buffer is thread safe, 
		 * means it allows one thread at a time to modify the original string.
		 * hence it is synchronized. does not allows multi-threading.
		 * Execution is slow compared to string builder
		 * but this safe because it is single threading low chance of getting data corrupted.
		 * less efficient but has safety
		 * 
		 * String Builder is another String class where it allows multi-threading
		 * to modify the original string.
		 * faster than string buffer,
		 * non synchronized means it allows multiple threads to modify string at a time.
		 * more efficient.
		 */
		System.out.println("after using String buffer class ");
		StringBuffer s1=new StringBuffer("sajid");
		System.out.println(s1);
		s1.replace(0, 1,"m");
		System.out.println(s1);
		
		System.out.println(s1.reverse());
		System.out.println(s1.append("ali"));
		System.out.println(s1.delete(0, 5));
		System.out.println(s1.indexOf("l"));
		System.out.println(s1.length());
		
	}
}
