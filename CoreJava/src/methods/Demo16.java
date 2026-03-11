package methods;
/* 
 * Method Over loading Rules:
 * 1.Method Name should be same.
 * 2.Argument List should be different.
 * 3.return type: different.
 * 4.access modifier: same or high
 * 
 * method Overriding Rules:
 * 1.should have is-a relationship(extends), inheritance is mandatory.
 * 2.method name should be same,
 * 3.return type should be same,
 * 4.Argument list should be same,
 * 5.access modifier: same or more.
 * 6.we cannot override method present in same class. means within the class we cannot override it.
 * 
 * final methods are inherited but we cannot change the content of it.
 * or implementation is not allowed in final methods.
 * 
 * while overriding methods 
 * if parent class method is static, overriding child class method should also be static.
 * if parent class method is non static then overriding child class method should also be non static.
 *  
 * 
 */
class A4
{
	//example for Overriding:
	void m1()
	{
		System.out.println("m1 method of Parent class ");
	}
}
class B4 extends A4
{
	void m1()
	{
		System.out.println("m1 method of child class ");
	}
}

public class Demo16
{
	public static void main(String[] args) 
	{
		B4 b4=new B4();
		b4.m1();
		
	}
	
}
