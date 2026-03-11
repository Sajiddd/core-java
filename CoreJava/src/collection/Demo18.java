package collection;
import java.util.PriorityQueue;

class Patient implements Comparable<Patient>
{
	int token;
	String name;
	
	Patient(String name, int token)
	{
		this.name=name;
		this.token=token;
	}
	//to print the content of the object we should override toString() method of object class
	public String toString()
	{
		return token+"-"+name;
	}
	@Override
	public int compareTo(Patient p2) 
	{
		//Auto boxing. converting int type to object type.
		Integer token1=this.token;
		Integer token2=p2.token;
		return token1.compareTo(token2);
	}
}

public class Demo18  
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
		
		Patient p1=new Patient("sajid",3);
		Patient p2=new Patient("ali", 2);
		Patient p3=new Patient("nadaf", 1);
	
		//now we add these objects to priority queue. for sorting 
		//if we want to sort using names then call the SortName() class as argument to queue.
		//PriorityQueue<Patient> queue=new PriorityQueue<Patient>(new SortName());
		
		PriorityQueue<Patient> queue=new PriorityQueue<Patient>();
		queue.offer(p3);
		queue.offer(p2);
		queue.offer(p1);
		System.out.println(queue);// here we get the "ClassCastException".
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
