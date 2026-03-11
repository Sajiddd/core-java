package thisKeyword;

class A
{
	String name;
	int age;
	
	/* when the name of both global variable and local variables are same,
	 * in order to access global variable we use "this" keyword. 
	 */
	A(String name, int age)
	{
		this.name=name;
		this.age=age;
	}
	
}
public class Demo1 
{
	/* this is a keyword which holds the address of the current object,
	 * we use "this" keyword to access the global variables,
	 * when the name of both global variable and local variables are same,
	 * in order to access global variable we use "this" keyword. 
	 * 
	 */
	public static void main(String[] args)
	{
		A a1=new A("sajid",31);
		System.out.println(a1.name);
		System.out.println(a1.age);
	}
}
