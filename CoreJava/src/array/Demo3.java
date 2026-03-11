package array;

public class Demo3 
{
	public static void main(String[] args) 
	{
	/* size of the array is fixed, once you create an array you cannot change the size, 
 	  in case if you changed the size then the old array gets destroyed and new array is created.
	 */
	//Example
	System.out.println("Array before resizing ");
	int[] a= new int[3];
	a[0]=10;
	a[1]=20;
	a[2]=30;
	//trying to resize the array by adding value.
	//a[3]=40;//here we will get "ArrayIndexOutOfBoundsException"
	for(int i=0;i<a.length;i++)
	{
		System.out.println(a[i]);
	}
	System.out.println("Array after resizing ");
	System.out.println("when you try to resize the exixiting array then the old array and its values are destroyed and new array is created ");
	a=new int[4];
	a[3]=40;
	for(int i=0;i<a.length;i++)
	{
		System.out.println(a[i]);
	}
	/* Two major Limitations of array: 
	 * 	1. array size is fixed, once specified the array size cannot resize it.
	 * 	2. array holds the values of same data type. because of this it is also called as Homogeneous.
	 * 	In order to overcome from these limitations we go with the concept called "Collections".
	 */
}

}
