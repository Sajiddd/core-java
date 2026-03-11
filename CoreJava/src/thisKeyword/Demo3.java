package thisKeyword;

class C
{
	int i,j,k,l,m,n,o;
	
	C()
	{
		System.out.println("this is constructor 1");
		i=10;
		j=20;
	}
	
	C(int k,int l)
	{
		this();//calling the first constructor.
		System.out.println("this is constructor 2");
		this.k=k;
		this.l=l;
	}
	
	C(int m, int n,int o)
	{
		this(30,40);//calling the 2nd constructor.
		System.out.println("this is constructor 3");
		this.m=m;
		this.n=n;
		this.o=o;
	}

}

public class Demo3 {
	
	public static void main(String[] args) {
		
		C c1=new C(50,60,70);//calling the third constructor.
		System.out.println(c1.i);
		System.out.println(c1.j);
		System.out.println(c1.k);
		System.out.println(c1.l);
		System.out.println(c1.m);
		System.out.println(c1.o);
		
		
		
		
	}
}
