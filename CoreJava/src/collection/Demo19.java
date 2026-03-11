package collection;
import java.util.Comparator;
import java.util.PriorityQueue;

class Employees 
{
	int id;
	String name;
	
	Employees(String name, int id)
	{
		this.name=name;
		this.id=id;
	}
	//to print the content of the object we should override toString() method of object class
	public String toString()
	{
		return id+"-"+name;
	}
	
}

class SortId implements Comparator<Employees>
{
	@Override
	public int compare(Employees p1, Employees p2) {
		Integer id1=p1.id;
		Integer id2=p2.id;
		return id1.compareTo(id2);
	}
	
}

public class Demo19 
{
	/* Default natural sorting order. DNSO. is sorting mechanism.
	 * comparable interface contains DNSO.
	 * if we want to implement sorting mechanism inside the same class 
	 * we use comparable interface uses DNSO.
	 * if we want to implement the sorting mechanism out side class 
	 * then we go with the comparator interface defining sorting mechanism in other class externally.
	 * by default comparable interface sorting mechanism supports string and int data types.
	 */
	
	public static void main(String[] args) {
		
		
		//now we add these objects to priority queue. for sorting 
		//if we want to sort using id's then call the SortId() class as argument to queue.
		//PriorityQueue<Employees> emp = new PriorityQueue<Employees>(new SortId());
		PriorityQueue<Employees> emp = new PriorityQueue<Employees>(new SortId());
		emp.offer(new Employees("sajid", 3));
		emp.offer(new Employees("ali", 2));
		emp.offer(new Employees("nadaf", 1));
		
		System.out.println("Employee id "+emp.poll());
		System.out.println("Employee id "+emp.poll());
		System.out.println("Employee id "+emp.poll());
		
		//because priority queue sorts only String and int data types 
		/* priority queue will not understand data type of object type.
		 * Patient is a object type.
		 * 
		 * so to sort object type data we should use comparable or comparator interface.
		 * because these interfaces have in build sorting mechanisms under them.
		 * both these interfaces supports Integer data types as well
		 * so we should first convert token no. int type to Integer type and then we should do sorting.
		 */
	}

}
