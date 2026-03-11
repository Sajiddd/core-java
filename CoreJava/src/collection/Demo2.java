package collection;

import java.util.ArrayList;

public class Demo2 
{
	public static void main(String[] args) 
	{
		/*list of type safety:
		 * means we can create list with specific or same data type. not generic type.
		 */
		
		//ArrayList<String> list1=new ArrayList<String>();
//		list1.add("sajid");
//		list1.add("ali");
//		list1.add("nadaf");
//		//list.add(123);//error we cannot add values other than String data type.
//		System.out.println(list1);
		
		ArrayList<String> list2=new ArrayList<String>();
		list2.add("agra");
		list2.add("bangalore");
		list2.add("chennai");
		System.out.println(list2);
		System.out.println(list2.remove("chennai"));
		System.out.println(list2);
		
		
//		//adding one list to another list.
//		list1.addAll(list2);
//		System.out.println(list1);
//		//removing list from another list
//		list1.removeAll(list2);
//		System.out.println(list1);
	}
}
