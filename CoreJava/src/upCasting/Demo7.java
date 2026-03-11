package upCasting;

class A5
{
	void m1()
	{
		System.out.println("hi");
	}
}
class B5 extends A5
{
	void m1()
	{
		System.out.println("bye");
	}
}
class C5 extends B5
{
	void m1()
	{
		System.out.println("tata");
	}
}
public class Demo7 
{
	//method that takes object type as an argument.
	void m1(A5 a4)
	{
		a4.m1();
	}
	
	public static void main(String[] args) 
	{
		Demo7 d7=new Demo7();
		
		A5 a5=new A5();
		d7.m1(a5);
		
		B5 b5=new B5();
		d7.m1(b5);
		
		C5 c5=new C5();
		d7.m1(c5);
		
		
//		A5 a6=new B5();
//		d7.m1(a6);
	}
}
