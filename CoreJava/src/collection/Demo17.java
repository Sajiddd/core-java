package collection;

import java.util.HashMap;

public class Demo17 
{
	public static void main(String[] args) {
		
		/* HashMap:
		 * is a class where we can store the data in the form of keys and values.
		 * points to remember:
		 * 1.insertion order is not preserved, 
		 * 2.index values are not supported,
		 * 
		 */
		
		HashMap<String, String> hashMap=new HashMap<String, String>();
		hashMap.put("FN", "sajid");
		hashMap.put("MN", "ali");
		hashMap.put("LN", "nadaf");
		System.out.println(hashMap);
		System.out.println(hashMap.containsKey("FN"));
		System.out.println(hashMap.get("LN"));
		
	}
}
