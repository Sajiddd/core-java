package collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class Demo23 
{
	public static void main(String[] args) 
	{
		//insertion order is not preserved its random.
		System.out.println("HashSet values ");
		HashSet<String> set = new HashSet<String>();
		set.add("A");
		set.add("B");
		set.add("C");
		set.add(null);//only one null allowed.
		set.add("A");//duplicates are not allowed.
		System.out.println(set);
		
		//insertion order is preserved its random.
		System.out.println("LinkedHashSet values ");
		LinkedHashSet<String> set2 = new LinkedHashSet<String>();
		set2.add("B");
		set2.add("C");
		set2.add("A");
		set2.add("A"); //duplicates are not allowed.
		set2.add(null);//only one null allowed. NullPointerException
		System.out.println(set2);
		
		//Note: where ever we find sorting mechanisms "null is not allowed". we cannot compare null values.
		//Note: sorting mechanism comes under two classes 1. priority queue class and 2.TreeSet class.
		System.out.println("TreeSet values ");
		TreeSet<String> set3 = new TreeSet<String>();
		set3.add("B");
		set3.add("C");
		set3.add("A");//insertion order is based on DNSO. sorting mechanism.
		set3.add("A"); //duplicates are not allowed.
		//set3.add(null);//null not allowed. we get 
		System.out.println(set2);
		
		System.out.println("priority queue values ");
		PriorityQueue<String> pq=new PriorityQueue<String>();
		pq.offer("sajid");
		pq.offer("ali");
		pq.offer("nadaf");
		//pq.offer(null);//null is not allowed. NullPointerException
		System.out.println(pq);
 	}
}
