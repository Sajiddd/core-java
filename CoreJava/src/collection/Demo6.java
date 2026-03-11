package collection;
import java.util.ArrayList;
import java.util.Comparator;

class MyComparator implements Comparator<Integer>
{
	/* we should override the compareTo method of Comparator interface.
	 * because it has the sorting mechanism under it.
	 *  
	 * Note:
	 * compareTo() method mechanism.
	 * if i1 is greater than i2
	 * then it returns positive 1
	 * and shifts the value to right side.
	 * 
	 * if i1 is less than i2 then
	 * it returns -1
	 * and shifts the value to left side.
	 * 
	 * //if we have to sort in descending order then 
	 * we should place - negative sign to the compare method.
	 * example: return -i1.compareTo(i2);
	 * 
	 * How to create our own sorting mechanism in java
	 * following are the steps to create our own sorting mechanism in java
	 * 1. we should create our own class,
	 * 2. in our class we should implement "Comparator" interface.
	 * 3. we should override the "compare method" present in compare interface
	 * 4. we should create the object of our class 
	 * 5. we should make use of sort() method present in ArrayList class.
	 * 6. we should pass this object of our own created class to this sort() method.
	 *    then sort() method will internally call compare() method present in our class
	 *    compare method will execute compareTo() method which is comparing two values.
	 *    then it will run our own sorting mechanism.
	 */
	@Override
	public int compare(Integer i1, Integer i2) 
	{
		System.out.println("i1 "+i1);
		System.out.println("i2 "+i2);
		System.out.println(i1.compareTo(i2));
		return i1.compareTo(i2);
	}
	
}
public class Demo6 
{
	/*if the interviewer says sort the values without using built-in methods 
	 * then we have to create our own sorting mechanism.
	 * we should use the method present in comparator interface 
	 * we should override it.
	 * 
	 */
	public static void main(String[] args) {
		
		ArrayList<Integer> values=new ArrayList<Integer>();
		values.add(200);
		values.add(100);
		//values.add(100);
		System.out.println("before sorting "+values);
		values.sort(null);
		
		MyComparator myComparator=new MyComparator();
		//we should pass the MyComparator class object as argument to sort method. 
		//here sort method is built-in method of ArrayList class.
		values.sort(myComparator);
		System.out.println(" After sorting "+values);
		
		
		
	}
}
