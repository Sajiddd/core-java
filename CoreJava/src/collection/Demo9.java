package collection;

public class Demo9 
{
	public static void main(String[] args) 
	{
		Integer i1 = Integer.valueOf(50);
		Integer i2=Integer.valueOf(50);
		int res = i1.compareTo(i2);
		System.out.println(res);//0
		
		Integer j1=Integer.valueOf(10);
		Integer j2=Integer.valueOf(20);
		int res2=j1.compareTo(j2);
		System.out.println(res2);//-1
		
		Integer k1=Integer.valueOf(20);
		Integer k2=Integer.valueOf(10);
		int res3=k1.compareTo(k2);
		System.out.println(res3);//1
		
	}
}
