package upCasting;

/* UpCasting:
 * Converting child class type to parent class type is called as UpCasting.
 * Rules for UpCasting:
 * class should have is-a relationship (extends), inheritance is mandatory.
 * 
 * if their are two methods with the same name,
 * present in both parent class and child class,
 * then child class method is executed because of overriding.
 */

class A
{
	void m1()
	{
		System.out.println(" m1 method of parent class ");
	}
}

class B extends A
{
	//overriding parent class method in child class.
	void m1()
	{
		System.out.println(" m1 method of child class ");
	}
}

public class Demo1 
{
	 public static void main(String[] args) 
	 {
		 B b1=new B();
		 A a1=b1;//AutoUpcasting. converting child class object to parent type object Automatically.
		 a1.m1();//this executes overriding method of child class. 
		 
		//A a1=(A)b1;//this is Explicit UpCasting. it is not required because we have Auto UpCasting.
	}
}
