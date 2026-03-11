package array;

public class Demo4 
{
	public static void main(String[] args) 
	{
		/*foreach loop is used to iterate through each element of the for loop.
		 * Limitation of this loop is we cannot specify index.
		 * we cannot skip the element 
		 * printing in reverse order is not possible. 
		 * 
		 * for i loop is used to read and write the values, specifically used for general purpose and primitive data types.
		 * foreach loop is used only to read the values, specifically used for arrays and collections.
		 */
		System.out.println("example of foreach loop ");
		String[] city=new String[3];
		city[0]="Agra";
		city[1]="Bangalore";
		city[2]="Chennai";
		
		System.out.println("=======================");
		System.out.println("reading from array.");
		for(String c:city)
		{
			System.out.println(c);//reading from array.
		}
		
		System.out.println("=======================");
		//writing to array
		System.out.println("writing to array.");
		for(int i=0;i<city.length;i++)
		{
			city[i]="Gokak"; //writing to array.
		}
		
		System.out.println("=======================");
		System.out.println("reading from array.");
		for(int i=0;i<city.length;i++)
		{
			System.out.println(city[i]);// reading from array.
		}
		
		
		
		
		
		
		
	}
}
