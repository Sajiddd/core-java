package collection;

import java.util.LinkedList;

public class Demo11 
{
	public static void main(String[] args) 
	{
		/* LinkedList:
		 * 1. LinkedList uses Double Linked List as Internal Data Structure.
		 * 2. LinkedList is best suitable for insertion and deletion operations.
		 * 3. LinkedList allows multiple threads to execute at a time.
		 * 
		 * LinkedList internal work flow:
		 * LinkedList uses Double Linked List as Internal Data Structure.
		 * it creates memories randomly and each memory holds the address
		 * of previous memory and the next memory, so it is called as Double linked list.
		 * so when we try to insert a element in LinkedList,
		 * it will modify the existing list, it will not destroy or create new list.
		 * so LinkedList is best for insertion or deletion operations.
		 * 
		 * all the arrayList methods are also applicable for LinkedList.
		 *  
		 * Array List Internal work flow:
		 * Array list uses Array as Internal data structure.
		 * if we try to modify the array it will destroy the old array and creates a new array.
		 * if we have to insert some values into array list then 
		 * array list will create another array and adds that value to the new array
		 * so here new array is created and the old copies of the old array is copied 
		 * to the new array.
		 * so this will create a lot of work to arrayList to this process becomes slow
		 * array list is suitable only for reading purpose.
		 */
		
		LinkedList<String> list=new LinkedList<String>();
		list.add("sajid");
		list.add("ali");
		list.add("nadaf");
		System.out.println(list);
		list.remove(1);
		System.out.println(list);
		
		System.out.println(list.get(0));
		
		list.add(1, "ali");
		System.out.println(list);
		
	}
}
