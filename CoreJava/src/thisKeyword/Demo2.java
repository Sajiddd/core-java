package thisKeyword;

class B
{
	/* this()
	 * this() is used to call one constructor from another constructor.
	 * Note: this() should be always the first statement in constructor or else compiler will throw error.
	 * 
	 *  this() calls the no arg constructor,
	 *  we want to call constructor which has arguments then we should specify the arguments in this() 
	 *  example: this(10,20) if we have to call 2 arg constructor.
	 */
	int i, j, l, m;
	
	B()
	{
		System.out.println("This is Constructor 1");
		i=10;
		j=20;
	}
	
	B(int l,int m)
	{
		this();//calling the no arg constructor.
		System.out.println("This is Constructor 2");
		this.l=l;
		this.m=m;
		
	}
}
public class Demo2 
{
		public static void main(String[] args)
		{
			//before using this()
//			B b1=new B(30,40);
//			System.out.println(b1.i);//0
//			System.out.println(b1.j);//0
//			System.out.println(b1.l);//30
//			System.out.println(b1.m);//40
			
			//after using this()
			B b1=new B(30,40);
			System.out.println(b1.i);
			System.out.println(b1.j);
			System.out.println(b1.l);
			System.out.println(b1.m);
		
		}
}
