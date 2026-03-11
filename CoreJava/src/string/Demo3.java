package string;

public class Demo3 
{
	/*
	 * method returns the address of the object,
	 * it is copied from the parent Object class super most class in java.
	 */
	 public static String toString(String s) 
	 {
	        return s.getClass().getName() + "@" + Integer.toHexString(s.hashCode());
	 }
	public static void main(String[] args) 
	{
		/* String objects are present in String pool,
		 * String is Immutable, means once we create object of String we cannot change it.
		 * Duplicate objects of String are not allowed.
		 */
		String name1="sajid";
		System.out.println(name1);
		System.out.println(Demo3.toString(name1));//new String object is created in memory.
		String name2="sajid";
		System.out.println(Demo3.toString(name2));
		/* if the String value is Duplicate then new object is not created, 
		 * name2 and name1 ref variables both poijnt to same String object. 
		 * out put:	sajid
					java.lang.String@68241f7
					java.lang.String@68241f7	
		 */
		String name3="ali";
		String name4=name1+name3;
		System.out.println(name4);
		System.out.println(Demo3.toString(name4));
	}
}
