package collection;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Demo14 
{
	public static void main(String[] args) 
	{
		/* Queue: is a interface
		 * uses the data structure which follows concept of First In First Out.
		 * whoever comes first executes first.
		 * 
		 * we are up casting linked list to Queue interface to use the FIFO concept.
		 * 
		 * .poll(): method removes and returns the first element of the queue.
		 *  it is similar to remove() method.
		 */
		
		Queue<String> clinic = new LinkedList<String>();
		clinic.offer("C");
		clinic.offer("B");
		clinic.offer("A");
		
		System.out.println("Doctor treet "+clinic.poll());
		System.out.println("Doctor treet "+clinic.poll());
		System.out.println("Doctor treet "+clinic.poll());
		
	}
}
