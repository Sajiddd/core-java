package constructors;

class B
{	
	int i=10;
	
}

class C
{
	int j=20;
	C()
	{
		
	}
}
public class Demo2 
{
	public static void main(String[] args) 
	{
		B b1=new B();//calling the default constructor.
		System.out.println(b1.i);
		
		C c1=new C();//calling the user defined constructor.
		System.out.println(c1.j);
	}
}
