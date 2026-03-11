package string;
/*if the interviewer asks to print the address of the String input 
 * then override the toString() method of Object class 
 * and edit it to return the address of the object.
 * 
 */
public class Demo2 
{
	static public String toString(String s) 
	{
        return s.getClass().getName() + "@" + Integer.toHexString(s.hashCode());
    }
	public static void main(String[] args)
	{
		String name="sajidali";
		System.out.println(name);//sajid ali
		
		//return the address of the String object "name".
		String s=Demo2.toString(name);
		System.out.println(s);//java.lang.String@972273f5
		
		String name1=new String("sajidali");
		System.out.println(Demo2.toString(name1));
		
	}
}
