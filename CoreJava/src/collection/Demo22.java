package collection;

import java.util.Set;
import java.util.TreeSet;

public class Demo22 
{
	public static void main(String[] args) 
	{
		/* points to remember in tree set.
		 * Tree Set: tree set is a class,
		 * it uses Default natural sorting order 
		 * sorting mechanism as a internal data structure.
		 * if values are String type then sorting will be based on alphabetically.
		 * if int values then ascending order.
		 * 
		 * null is not allowed.
		 * index not supported.
		 * duplicates are not allowed.
		 * insertion order is based on sorting mechanism.
		 */
		
		Set<String> set=new TreeSet<String>();
		set.add("A");
		set.add("C");
		set.add("B");
		set.add("C");
		
		System.out.println(set);
	}
}
