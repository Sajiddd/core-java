package interFace;
/* two interfaces with same method,which is present in both the interfaces 
 * if we call, that method in the class which implements both the interfaces,
 * then overriding that method in child class is mandatory.
 * because of ambiguity, because of duplicate methods present in interfaces.
 */


interface A4 
{
	default void m1()
	{
		System.out.println("m1 method of interface A4");
	}
}

interface B4 
{
	default void m1()
	{
		System.out.println("m1 method of interface B4");
	}
}

class C4 implements A4,B4
{
	public void m1()
	{
		A4.super.m1();
		B4.super.m1();
		System.out.println("m1 method of child class.");
	}
	/*if we want to call the parent class duplicate method,
	 * which is present in parent interface,
	 * then we have to use super keyword this calls the parent interface method.
	 */
}
public class Demo6 
{
	public static void main(String[] args) {
		
		C4 c4=new C4();
		c4.m1();
		/* if the method which has same name and signature,
		 * present in both parent and child class then child class
		 * method will always execute.
		 */
	}
}
