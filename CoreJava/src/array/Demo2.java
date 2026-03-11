package array;

public class Demo2 
{
	public static void main(String[] args) 
	{
		//Actual way of creating an Array.
		int[] a= new int[3]; //new keyword is used to create array and 3 is the size of the array.
		//storing values inside the array.
		a[0]=10;
		a[1]=20;
		a[2]=30;
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
	}
}
