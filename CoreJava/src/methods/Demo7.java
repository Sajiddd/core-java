package methods;

class G
{
	//example of sending input as an array to a method and returning output as an array.
	
	//developing a method that receives array as argument and returns array.
	static int[] displayNumbers(int[] a)
	{
		return a;
	}
	
}

public class Demo7 
{
	public static void main(String[] args) 
	{
		//creating array and sending array as input to a method.
		int[] a=new int[5];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		
		int[] res=G.displayNumbers(a);//receiving array sent by method or receiving array returned by method.
		
		//printing the array values.
		for(int v:res)
		{
			System.out.println(v);
		}
	}
}
