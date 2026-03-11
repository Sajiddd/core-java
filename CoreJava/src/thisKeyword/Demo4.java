package thisKeyword;

class D
{
	/*note: constructors calling each other is not allowed, 
	 * means third constructor calling 2nd and 1st is allowed,
	 * but 1st constructor calling third constructor will end up in infinite calling loop.  
	 * if we try to perform this will end up with recursive constructor invocation error. 
	 */
	int i,j,k,l,m,n,o;
	
	D()
	{
		//this(50,60,70);here we recursive problem means constructors calling each other will get into infinite loop.
		System.out.println("this is constructor 1");
		i=10;
		j=20;
	}
	
	D(int k,int l)
	{
		this();//calling the first constructor.
		System.out.println("this is constructor 2");
		this.k=k;
		this.l=l;
	}
	
	D(int m, int n,int o)
	{
		this(30,40);//calling the 2nd constructor.
		System.out.println("this is constructor 3");
		this.m=m;
		this.n=n;
		this.o=o;
	}

}

public class Demo4 {
	
	public static void main(String[] args) {
		
		D d1=new D(50,60,70);//calling the third constructor.
		System.out.println(d1.i);
		System.out.println(d1.j);
		System.out.println(d1.k);
		System.out.println(d1.l);
		System.out.println(d1.m);
		System.out.println(d1.o);
		
		
		
		
	}
}
