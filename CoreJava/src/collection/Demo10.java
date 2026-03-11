package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


class SortById implements Comparator<Worker>
{

	@Override
	public int compare(Worker w1, Worker w2) {
		//autoBoxing.
		Integer i1=w1.id;
		Integer i2=w2.id;
		return i1.compareTo(i2);
	}
	
}

class SortByName implements Comparator<Worker>
{

	@Override
	public int compare(Worker w1, Worker w2)
	{
		String name1=w1.name;
		String name2=w2.name;
		return name1.compareTo(name2);
	}
	
}
class Worker
{
	int id;
	String name;
	
	Worker(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	
	//to print the content of the object we should override toString() method of object class.
	public String toString()
	{
		return id+"-"+name;
	}
}
public class Demo10 
{
	public static void main(String[] args) 
	{
		//worker 1
		Worker w1=new Worker(4, "sajid");
		//worker 2
		Worker w2=new Worker(3, "ali");
		//worker 3
		Worker w3=new Worker(2, "nadaf");
		
		//Adding worker objects to ArrayList.
		ArrayList<Worker> alist=new ArrayList<Worker>();
		alist.add(w1);
		alist.add(w2);
		alist.add(w3);
		alist.add(new Worker(1, "bhanu"));
		System.out.println(alist);
		
		SortById sbid=new SortById();
		Collections.sort(alist, sbid);
		System.out.println(alist);
		
		System.out.println("sorting by name ");
		
		SortByName sbn=new SortByName();
		Collections.sort(alist, sbn);
		System.out.println(alist);
		
	}
}
