package array;

public class Demo1 
{
	public static void main(String[] args) 
	{
	/* Topic: Array.
	 * (Points to remember in Array)
	 * 1. Array is a group of values of same type.
	 * 2. Array used to store multiple values of same type in Array Variable.
	 * 3. Array is non primitive data type in java.
	 * 4. we cannot store multiple values in a variable, 
	 *    so to store 100 values we should create 100 variables that's not feasible method,
	 *    so we use array to store multiple values of same type.
	 * 5. each element or value or cell in array has its own index values,
	 * 	  index values are used to access elements of the array.
	 * 	  index value starts from "0" and array's length is always "size-1".
	 * 	  example if the array has 5 values then index starts from "0" and its length is Array size-1 5-1, i.e 4. 0 to 4.
	 * 6. size of the array is fixed, once you create an array you cannot change the size, 
	 * 	  in case if you changed the size then the old array gets destroyed and new array is created.
	 * 7. Two major Limitations of array: 
	 * 		1. array size is fixed, once specified the array size cannot resize it.
	 * 		2. array holds the values of same data type. because of this it is also called as Homogeneous.
	 * 		In order to overcome from these limitations we go with the concept called "Collections".
	 *
	 * jagged array: jagged array: the array which has different no.of columns for each row.
	 *              in array specifying column size not mandatory.
	 *  
	 *  points to remember in simple words imagination.              
	 *  1D array: creates only Rows.
	 *  2D array: creates table of Rows and columns format.
	 *  3d array: creates multiple tables of rows and columns format.           
	 */
	//Example of Array.
	
	//declaration and creation of array
	int[] a= {10,20,30};
	//we use for loop to print the values of array.
	System.out.println("Printing array values");
	for(int i=0;i<=2;i++)
	{
		//System.out.println(a[3]);//if we specify wrong index then we get "ArrayIndexOutOfBoundsException"
		System.out.println(a[i]);
	}
	System.out.println("===========================");
	
	//Printing array values in reverse order.
	System.out.println("Printing array values in reverse order");
	for(int i=2;i>=0;i--)
	{
		System.out.println(a[i]);
	}
	System.out.println("=======================");
	//using ".length" function to get the size of the array.
	System.out.println("using .length function to get the size of the array");
	int[] b= {10,20,30,40,50,60,70,80};
	int size=b.length;
	System.out.println("size of the array is "+size);
	System.out.println("printing the array values using .length function ");
	for(int i=0;i<size;i++)
	{
		System.out.println(b[i]);
	}
	System.out.println("printing array values in reverse order");
	for(int i=size-1;i>=0;i--)
	{
		System.out.println(b[i]);
	}
	//improved version .length function directly without creating size variable. 
	//" . " dot is access operator used to access member of non primitive type. array is non primitive type.
	System.out.println("====================");
	for(int i=0;i<b.length;i++)
	{
		System.out.println(b[i]);
	}
	
	}
	
}
