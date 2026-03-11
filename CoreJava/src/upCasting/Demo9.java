package upCasting;
/* Method Overriding Rule:
 * return type of method:
 * if it is primitive, return type of overridden method and overriding method should be same,
 * if it is non primitive, return type of overridden method and overriding method 
 * should be same, or co-variant, means return type should be same as class name or its child.
 * 
 * in this example Object is the Ultimate Parent class
 * String is the child class of Object class.
 */
class A6
{
	Object m1()
	{
		System.out.println("m1 method of parent Object class.");
		return new Object();
	}
}
class B6 extends A6
{
	String m1()
	{
		System.out.println("m1 method of child String class");
		return "Sajid";
	}
}

public class Demo9 
{
	public static void main(String[] args) {
		
		A6 a6=new B6();
		a6.m1();
	}
}
