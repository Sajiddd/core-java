package collection;

import java.util.ArrayList;
import java.util.LinkedList;

public class Demo25 {

	public static void main(String[] args) {
		
		ArrayList<String> list=new ArrayList<String>();
		list.add("A");
		list.add("A");
		list.add("A");
		list.add("A");
		System.out.println(list);
		
		LinkedList<String> list2=new LinkedList<String>();
		list2.add("A");
		list2.add("A");
		list2.add("A");
		list2.add("A");
		
		System.out.println(list2);
	}
}
