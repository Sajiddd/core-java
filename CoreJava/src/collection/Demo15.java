package collection;
import java.util.PriorityQueue;

public class Demo15 
{
	public static void main(String[] args) 
	{
		/* Priority Queue:
		 * is a class, in this execution happens based on the priority.
		 * if the input is String priority is based on alphabetical order,
		 * if input is integer priority is given based on ascending order.
		 * 
		 * .poll(): method removes and returns the first element of the queue.
		 *  it is similar to remove() method.
		 */
		
		PriorityQueue<String> clinic = new PriorityQueue<String>();
		clinic.add("B");
		clinic.add("C");
		clinic.add("A");
		
		System.out.println("Doctor treat "+clinic.poll());
		System.out.println("Doctor treat "+clinic.poll());
		System.out.println("Doctor treat "+clinic.poll());
		
		/*	OutPut:
		 * 	Doctor treat A
			Doctor treat B
			Doctor treat C
		 */
	}
}
