package upCasting;
/* Method overriding is the example for Runtime PolyMorphism.
 * because method resolution is taken care by jvm in runtime.
 * so it is called as runtime polyMorphism.
 * 
 */
class A3
{
	void m1()
	{
		System.out.println("m1 method of A2 Parent class");
	}
}

class B3 extends A3
{
	void m1()
	{
		System.out.println("m1 method os B2 Child class");
	}
}

class C3 extends B3
{
	void m1()
	{
		System.out.println("m1 method os C2 Child class");
	}
}
public class Demo6 
{
	//method taking class object as an argument.
	void m1(A3 a3)
	{
		a3.m1();
	}
	
	public static void main(String[] args) 
	{
		
		//creating object of A3 parent class
		A3 a3=new A3();
		//calling the non static method of Demo6 class. and passing the object of A3 class as an Argument.
		Demo6 d6=new Demo6();
		d6.m1(a3);
		
		B3 b3=new B3();
		d6.m1(b3);
		
		C3 c3=new C3();
		d6.m1(c3);
		
		
		
		
	}
}
