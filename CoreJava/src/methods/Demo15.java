package methods;

public class Demo15
{
	/* Q: when to create static methods? non static methods?
	 * Answer: by default we should create static method only,
	 * because if we create non static method it creates a new copy,
	 * so we should avoid creating unnecessary copies.
	 * 
	 * we should create non static method,
	 * only if when we are trying to access at least one non static member of the class.
	 * 
	 */
	
	int i=10;
	static int j=20;
	
	static void m1()
	{
		System.out.println("m1 method");
	}
	
	static void m2()
	{
		System.out.println(Demo15.j);
	}
	
	void m3()
	{
		System.out.println(i);//here we accessing non static member of the class so method will be non static.
		System.out.println(j);//we can access static variable inside non static method directly.
		
		/*Note: we can access static variable inside non static method directly,
		 * but we can't access non static variable inside a static method directly, 
		 * we should create an object first.
		 */
	}
	
	public static void main(String[] args) {
		
		Demo15.m1();
		Demo15.m2();
		
		Demo15 d1=new Demo15();
		d1.m3();
	}
}
