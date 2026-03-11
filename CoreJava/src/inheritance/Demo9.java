package inheritance;

/* Variable preferences 
 * parent class global variable: super variable,
 * Global variable of current class
 * local variable of constructor or method.
 * 
 * if both global variable and local variable has same name then local variable gets first preference.
 * 
 * if their is no current class global variable then parent class super variable gets first preference.
 * 
 * this. is used to access current class global variable.
 * 
 * super. is used to access parent class variable.
 * 
 * if both global variable and local variable has same name then in order to access global variable we use "this." keyword.
 * if both global variable of child class and global variable parent class are with same name then,
 * in order to access parent global variable we use "super." keyword.
 */

class GrandFather
{
	int i=10;
	static int j=100;
}
class Daddy extends GrandFather
{
	int i=20;
	static int j=200;
	
	void m1()
	{
		int i=30;
		System.out.println(" local variable "+i);
		System.out.println(" global variable "+this.i);
		System.out.println(" parent class global variable or super variable "+super.i);
		
		System.out.println(" Accessing static variables ");
		System.out.println(" static global variable of child class "+Daddy.j);
		System.out.println(" static global variable of parent class "+GrandFather.j);
		
	}
}
public class Demo9 
{
	public static void main(String[] args) {
		
		Daddy d1=new Daddy();
		d1.m1();
		
		
	}
}
