package upCasting;

class A2
{
	static void m1(A2 a2)
	{
		System.out.println("m1 method of A2 Parent class");
	}
}

class B2 extends A2
{
	static void m1(B2 b2)
	{
		System.out.println("m1 method os B2 Child class");
	}
}

class C2 extends B2
{
	static void m1(C2 c2)
	{
		System.out.println("m1 method os C2 Child class");
	}
}
public class Demo5 
{
	public static void main(String[] args) 
	{
		A2 a2=new A2();
		
		B2 b2=new B2();
		
		C2 c2=new C2();
		
		A2.m1(a2);
		B2.m1(b2);
		C2.m1(c2);
	}
}
