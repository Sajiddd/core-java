package collection;

import java.util.ArrayList;
import java.util.Collections;

public class Demo5 
{
	/* sorting the array list in ascending order using built-in methods.
	 */
	public static void main(String[] args) {
		
		ArrayList<Integer> names=new ArrayList<Integer>();
		names.add(300);
		names.add(200);
		names.add(100);
		System.out.println("Before Sorting "+names);
		//for sorting we use sort method present in collections class
		Collections.sort(names);
		System.out.println("Sorting in ascending order "+names);
		//if we want to print it in reverse order
		Collections.sort(names,Collections.reverseOrder());
		System.out.println("Sorting in decending order "+names);
				
	}
}
