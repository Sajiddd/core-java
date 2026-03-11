package collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;

public class Demo24 
{
	public static void main(String[] args) 
	{
		/* Map: is an interface.
		 * 1. Hashtable is a class implements Map interface.
		 * 2. Hashtable allows us to store values based on "key". instead of index.
		 * 3. insertion order is not preserved, means when we insert values they are stored in random way.
		 * 4. null is not allowed.
		 * 5. no index, supports "key", values are stored based on the keys.
		 * 6. thread safe. execution one thread at a time.
		 *  for retrieving any value we don't have to remember its index 
		 *  by specifying the key we can get the value.
		 *  
		 *  Note: hashTable and HashMap all the points are same except one thing
		 *  		hashtable is thread safe and HashMap is not thread safe (Allows multi-threading).
		 *  		LinkedHashMap is not thread safe (Allows multi-threading).
		 *  		and insertion order is preserved.
		 *  Note: wherever we find "Linked" word in ArrayList (LinkedList), set (linkedHashSet), 
		 *        and map (LinkedHashMap) then, we should consider their values insertion order is preserved.
		 */
		
		Hashtable<String, String> values = new Hashtable<String, String>();
		values.put("FN","sajid");
		values.put("MN", "ali");
		values.put("LN", "nadaf");
		values.put("MN", "ali");
	
		System.out.println(values);
		//we get retrieve values based on the key we specify.
		System.out.println(values.get("LN"));
		
		//HashMap
		System.out.println("HashMap values ");
		HashMap<String, String> hpvalues = new HashMap<String, String>();
		hpvalues.put("FN", "sajid");
		hpvalues.put("MN", "ali");
		hpvalues.put("LN", "nadaf");
		hpvalues.put("FN", "wajid");
		
		//keys cannot be duplicate, if we try to add value to the same key then it overrides the key value.
		hpvalues.put("FN", "wajid");
		System.out.println(hpvalues);
		System.out.println(hpvalues.get("FN"));
		
		//LinkedHashMap
		System.out.println("LinkedHashMap");
		LinkedHashMap<String, String> map=new LinkedHashMap<String, String>();
		map.put("FN","mohammad");
		map.put("MN", "sab");
		map.put("LN", "nadaf");//insertion order is preserved.
		map.put("FN", "majid");
		map.put(null, null);
		map.put(null, null);
		System.out.println(map);
		//for printing
		Set<String> allKeys = map.keySet();
		for(String key:allKeys)
		{
			map.get(key);
		}
		
		//treeMap
		TreeMap<String, String> tmap=new TreeMap<String, String>();
		tmap.put("B","ball");
		tmap.put("C", "cat");
		tmap.put("A", "apple");
		//we can print values using for each or direct SOP statement.
//		Set<String> allkeys = tmap.keySet();
//		for(String key:allkeys)
//		{
//			System.out.println(tmap.get(key));
//		}
		//tmap.put(null, null);//null is not allowed. key cannot be null
		System.out.println(tmap);
		//treeMap uses DNSO default natural sorting order or sorting mechanism to sort the values.
		//sorting mechanism is based on if it is String then Alphabetical order. for integer: Ascending order.
	}
}
