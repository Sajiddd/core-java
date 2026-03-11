package downCasting;
/*
 * DownCasting:
 * Converting parent class type to child class type is called as DownCasting,
 *  Rules for DownCasting
 *  1. DownCasting works only if the class is previously UpCasted.
 *  means to perform downCasting first UpCasting of that class is mandatory.
 *  
 *  2.DownCast Automatically is not allowed,
 *  so we should specify the explicit downCast conversion condition.
 *  
 *  
 */
class A4
{
	void m1()
	{
		System.out.println("m1 method of parent class");
	}
	
	void m2()
	{
		System.out.println("m2 method of parent class");
	}
}

class B4 extends A4
{
	void m2()
	{
		System.out.println("m2 method of child class");
	}
	
	void m3()
	{
		System.out.println("m3 method of child class");
	}
}
public class Demo1 
{
	public static void main(String[] args) 
	{
		A4 a1=new B4();//UpCasting.
		
		B4 b4=(B4)a1;//Explicit DownCasting.
		b4.m1();
		b4.m2();
		b4.m3();
	}
}
