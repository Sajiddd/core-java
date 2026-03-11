package methods;

/*sending multiple values and storing multiple values of same type in method.
 * 
 */
class F
{
	static int[] doArthmetic(int i, int j)
	{
		System.out.println("Arthmetic operations + - * / % ");
		 //return i+j;//this will return only single value variable
		 //if we want to return multiple values we should use array.
		
		int[] res=new int[5];
		res[0]=i+j;
		res[1]=i-j;
		res[2]=i*j;
		res[3]=i/j;
		res[4]=i%j;
		
		return res;
		
	}
}
public class Demo6 
{
	public static void main(String[] args) 
	{
		int[] result=F.doArthmetic(10,5);
		
//		for(int i=0;i<result.length;i++)
//		{
//			System.out.println(result[i]);
//		}
		
		//for each loop.
		for(int v:result)
		{
			System.out.println(v);
		}
	}
}
