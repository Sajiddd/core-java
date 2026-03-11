package collection;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Set;

public class Demo16 
{
	public static void main(String[] args) 
	{
		/* hashTable 
		 * is a class, where we can store data in the form of keys and values.
		 * insertion order is random, insertion order is not preserved.
		 * index values are not supported.
		 * null values are not allowed.
		 */
		
		Hashtable<String ,String> ht=new Hashtable<String, String>();
		
		ht.put("MN", "ali");
		ht.put("LN", "Nadaf");
		ht.put("FN", "sajid");
		//ht.put(null, null);//NullPointerException
		
		System.out.println(ht);
		
		System.out.println(ht.contains("sajid"));//true
		System.out.println(ht.containsKey("LN"));//true
		System.out.println(ht.get("MN"));
		
		//returns all the keys 
		Set<String> k = ht.keySet();//method returns key set. 
		for(String v:k)
		{
			System.out.println(v);
		}
		
		//returns the all the values present in hash table in collection  
		
		 Collection<String> values = ht.values();
		 for(String v:values)
		 {
			 System.out.println(v);
		 }
	}
}
