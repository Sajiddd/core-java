package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class MyClassComparator implements Comparator<String>
{

	@Override
	public int compare(String s1, String s2) {
		System.out.println("s1 "+s1);
		System.out.println("s2 "+s2);
		return s1.compareTo(s2);
	}
	
}
public class Demo7 
{
	//sorting string objects with our own sorting mechanism.
	
	public static void main(String[] args) {
		
		//sorting using built-in functions
		ArrayList<String> alphabets=new ArrayList<String>();
		alphabets.add("B");
		alphabets.add("A");
		System.out.println("Sorting using built-in functions ");
		System.out.println("Before sorting "+alphabets);
		Collections.sort(alphabets);
		System.out.println("after sorting "+alphabets);
		
		System.out.println("Sorting using our own sorting mechanism ");
		MyClassComparator mcc=new MyClassComparator();
		alphabets.sort(mcc);
		System.out.println(alphabets);
	}
}
