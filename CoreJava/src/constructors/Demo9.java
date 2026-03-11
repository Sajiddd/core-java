package constructors;

class A3
{
	final int i=10;
	final int j;
	final int k;
	
	static final int l=40;
	static final int m;
	
	static
	{
		//static final variable can be initialized inside static block.
		m=20;
	}
	
	//non static block
	{
		//non static final variable can also be initialized inside the non static block.
		j=30;
	}
	
	//non static final variable can also be initialized inside the constructor.
	A3()
	{
		System.out.println("constructor");
		k=50;
	}
	
}
public class Demo9 {
	
	
	
	public static void main(String[] args) {
		
		A3 a3=new A3();
		System.out.println(A3.m);
		
		System.out.println(a3.i);
		System.out.println(a3.j);
		System.out.println(a3.k);
	}
}
