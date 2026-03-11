package downCasting;

class A
{
	void m1()
	{
		System.out.println("m1 method of parent class A");
	}
	
	void m2()
	{
		System.out.println("m2 method of parent class A");
	}
}

class B extends A
{
	void m2()
	{
		System.out.println("m2 method of child class B");
	}
	
	void m3()
	{
		System.out.println("m3 method of child class B");
	}
}
class C extends B
{
	void m2()
	{
		System.out.println("m2 method of child class C");
	}
	
	void m3()
	{
		System.out.println("m3 method of child class C");
	}
}

public class Demo2 
{
	public static void main(String[] args) 
	{
		//UpCasting C to B to A
		
		//UpCasting C to B
		B b1=new C();
		b1.m1();
		b1.m2();
		b1.m3();
		
		//UpCasting B to A
		A a1=b1;
		a1.m1();
		a1.m2();
				
		//Down Casting A to B
		B b2=(B)a1;//Explicit DownCasting.
		b2.m1();
		b2.m2();
		b2.m3();
		
		//DownCasting B to C
		C c1=(C)b2;
		c1.m1();
		c1.m2();
		c1.m3();
		
		//UpCasting C to Direct A
		A a2=new C();
		a2.m1();
		a2.m2();
		
		//DownCasting A to C
		C c2=(C)a1;
		c2.m1();
		c2.m2();
		c2.m3();
		
		//DownCasting B to C
		C c3=(C)b2;
		c3.m1();
		c3.m2();
		c3.m3();
	}
}
