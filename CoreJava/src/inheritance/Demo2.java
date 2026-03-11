package inheritance;


/* multilevel inheritance: class D extends class C, class E extends D
 * 
 *  grand father> father> son.
 */
class C
{
	int i=20;
	
	void m1()
	{
		System.out.println(i);
	}
}

class D extends C
{
	
	
}
class E extends D
{
	
	
}

public class Demo2 
{
	public static void main(String[] args) 
	{
//		C c1=new C();
//		System.out.println(c1.i);
		
		D d1=new D();
		System.out.println(d1.i);
		
		E e1=new E();
		System.out.println(e1.i);
	}
}
