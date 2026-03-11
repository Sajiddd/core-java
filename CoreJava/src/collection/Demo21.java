package collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo21 
{
	public static void main(String[] args) 
	{
		/* Points to remember in LinkedHashSet
		 * the only difference between hashSet and LinkedHashSet is 
		 *  linkedHashSet will preserve the insertion order.
		 *  
		 *  1.is a class,
		 *  2. only one null allowed, multiple null not allowed.
		 *  3. duplicate values are not allowed.
		 *  4. insertion order is preserved.
		 *  5. index is not supported.
		 *  
		 *  we can print set values using the following options
		 *  1. using direct SOP statement
		 *  2. using while loop under it using iterator() method.
		 *  3. using for each loop.
		 */
		//HashSet<String> set=new HashSet<String>();//class
		Set<String> set =new LinkedHashSet<String>();//class up casted to Set interface. 
		set.add("sajid");
		set.add("sajid");//Duplicates are not allowed. it will not throw error but it will not print it.
		set.add("nadaf");
		set.add(null);//only one null allowed.
		set.add(null);//multiple nulls are not allowed. it will not throw error but it will not print it.
		set.add("ali");
		
		System.out.println(set.size());
		System.out.println(set);
		
		// printing set values using while loop under it using iterator() method.
		System.out.println("printing set values using while loop under it using iterator() method");
		Iterator<String> setValues = set.iterator();
		while(setValues.hasNext())
		{
			System.out.println(setValues.next());
		}
		
		System.out.println("printing set values using for each loop.");
		for(String value:set)
		{
			System.out.println(value);
		}
	}
}
