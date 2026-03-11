package collection;

import java.util.ArrayList;

public class Demo1 
{
	public static void main(String[] args) 
	{
	/* Collections:
	 * Collection is an interface,
	 * collection is Heterogeneous,means it allows us to store values of different data types under it.
	 * in collection size is dynamic.
	 * In java Iterable is the super most interface, 
	 * collection interface extends Iterable interface.
	 * under collection interface we have different types of interfaces: list, queue and set.
	 * 
	 * under list: we have ArrayList and LinkedList classes that implements parent List interface,
	 * under Queue: we have Queue and dequeue interfaces
	 * under set: we have hashmap and hashset classes which implements set interface.
	 * 
	 * list: points to remember
	 * 1. allows duplicate values 
	 * 2. insertion order is preserved. means it supports index.
	 * 
	 */
		//creating list 
		//ArrayList list=new ArrayList();
		
		//up casting ArrayList class to Collection interface to use methods of collection interface.
		ArrayList list =new ArrayList();
		list.add("abc");
		list.add("xyz");
		list.add("pqr");
//		list.add(true);
//		list.add(false);
		//here 123 are Integer type values,converting primitive type to object type auto boxing. 
		//list.add(123);
		
		Demo1 d1=new Demo1();
		//list.add(d1);//adding object of class to list.
		
		/* printing the list.
		 * no need of for loop. because println() method calls internally
		 * toString() method which is overridden in string class
		 * to print the content of the object directly.
		 */
		System.out.println(list);
		list.remove("xyz");
		System.out.println(list);
		
		System.out.println(list.get(0));//prints the value present at the particular index
		System.out.println(list.set(2,"lmn"));//replaces value with the given value of given index.
		System.out.println(list);
		System.out.println(list.size());//prints the size of the list.
		
	}
}
