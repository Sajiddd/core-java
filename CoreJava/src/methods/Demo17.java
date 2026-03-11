package methods;

class A5
{
	void m1()
	{
		System.out.println("m1 method of parent class ");
	}
	
	void m2()
	{
		System.out.println("m2 method of class parent class ");
	}
}

class A6 extends A5
{
	
	void m2()
	{
		System.out.println("m2 method of child class ");
	}
	
	void m3()
	{
		System.out.println("m3 method of child class ");
	}
}
public class Demo17
{
	public static void main(String[] args) {
		
		
		A6 a6=new A6();
		a6.m1();
		a6.m2();//m2 method of parent class is overridden in child class, so child class m2 method is executed.
		a6.m3();

	}
}
