package upCasting;

class A1
{
	void m1()
	{
		System.out.println("m1 method of parent class ");
	}
	
	void m2()
	{
		System.out.println("m2 method of parent class ");
	}
}

class B1 extends A1
{
	void m2()
	{
		System.out.println("m2 method of child class");	
	}
	
	void m3()
	{
		System.out.println("m3 methodd of child class ");
	}
}
public class Demo3 
{
	public static void main(String[] args) 
	{
		A1 a1=new B1();//UpCasting. shortcut, code optimization.
		a1.m1();
		a1.m2();
		//a1.m3();
	/* we cannot call this method because m3 method is present in child class, 
	 * it is not present in parent class,
	 * so child to parent reverse inheritance is not allowed hence parent class A1 will not get m3 method.
	 */
	}
	
}
