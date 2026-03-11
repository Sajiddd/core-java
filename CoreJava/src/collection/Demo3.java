package collection;

import java.util.ArrayList;

public class Demo3 
{
	public static void main(String[] args)
	{
		/*Array list: points to remember
		 * 1. Allows duplicate values 
		 * 2. Allows multiple duplicate values 
		 * 3. allows null and multiple null values.
		 * 4. provides insertion order.
		 * 5. supports index.
		 */
		
		ArrayList<String> list=new ArrayList<String>();
		list.add("sajid");
		list.add(null);
		list.add(null);
		list.add("sajid");
		System.out.println(list);
		System.out.println(list.get(0));//supports index.
		
		ArrayList<String> list2=new ArrayList<String>();
		list2.add("ali");
		list2.add("nadaf");
		
		list.addAll(list2);//adding all list objects to another list. using addAll() method.
		System.out.println(list.contains("nadaf"));//returns true.
		
		//returns true, checking all the objects of list are present or not
		System.out.println(list.containsAll(list2));//returns true.
		
		/*output: [sajid, null, null, sajid]
		 * allows insertion order. means prints the values same as specify.
		 * and it supports index also.
		 */
	}
}
