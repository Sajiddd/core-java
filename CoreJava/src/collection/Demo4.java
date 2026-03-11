package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo4 
{
	public static void main(String[] args)
	{
		/* iterable: interface is for "for each loop".
		 * where as,
		 * iterator: is a method present in ArrayList class.
		 * is used for looping purpose.
		 * to use this we should call a method "iterator()" of ArrayList class
		 */
		ArrayList<String> names=new ArrayList<String>();
		names.add("sajid");
		names.add("ali");
		names.add("nadaf");
		//we can print these values using SOP directly, or using for each,or using for i and or iterator.
		System.out.println(names);
		
		System.out.println("=================");
		
		//using for each
		for(String n:names)
		{
			System.out.println(n);
		}
		
		System.out.println("=================");
		//using for i
		for(int i=0;i<names.size();i++)
		{
			System.out.println(names.get(i));
		}
		
		System.out.println("=================");
//		//using iterator
		Iterator<String> iNames = names.iterator();
//		System.out.println(iNames.hasNext());
//		System.out.println(iNames.next());
//		System.out.println(iNames.hasNext());
//		System.out.println(iNames.next());
//		System.out.println(iNames.hasNext());
//		System.out.println(iNames.next());
//		System.out.println(iNames.hasNext());
		//System.out.println(iNames.next());//NoSuchElementException
		
		//using iterator inside while loop 
		while(iNames.hasNext())
		{
			String n = iNames.next();
			System.out.println(n);
		}
		
		/* has.next(): method checks the next element is present or not in array list.
		 * if present returns true, if not present returns false.
		 * next(): method will go to the next element and prints the next element.
		 * 
		 * if there is no element present next in array list then the next()
		 * has.next() method returns false and next() method returns "NoSuchElementException".
		 * 
		 * we have to run the iterator until the last element of the array list 
		 * we dont know the limit so we use iterator in while loop.
		 * if the while condition returns false then the loop should exit.
		 */
	}
}
