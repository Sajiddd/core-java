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

class D
{
	
}

class E extends D
{
	//overriding parent class method in child class.
	void m1()
	{
		System.out.println(" m1 method of child class ");
	}
}

public class Demo2 
{
	 public static void main(String[] args) 
	 {
		//E e1=new E();
		//D d1=e1; //AutoUpcasting.
		//d1.m1();//m1 method is not present in parent class, so inheritance is not possible from child to parent.
	 }
}
