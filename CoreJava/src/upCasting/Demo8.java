package upCasting;

class AA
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
class BB extends AA
{
	//overriding method.
	void m2()
	{
		System.out.println("m2 method of child class");
	}
	void m3()
	{
		System.out.println("m3 method of child class");
	}
}
public class Demo8 
{
	//method that takes object type variable as an argument
	static void m1(AA a1)//runtime method resolution. JVM is responsible for it.
	{
		a1.m2();
	}
	
	public static void main(String[] args)
	{
		BB bb=new BB();
		Demo8.m1(bb);
	
	}
}
