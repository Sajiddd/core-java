package inheritance;
/*
 * constructor chaining:
 * calling one constructor from another constructor is called as constructor chaining.
 * this we can achieve using this() and super() 
 * note: this() calls another constructor within same class,
 * super() is used to call parent class constructor.
 */
class Dad
{
	int i;
	Dad()
	{
		System.out.println(" user defined No arg constructor.");
	}
	
	Dad(int i)
	{
		this.i=i;
		System.out.println(this.i);
	}
	void m1()
	{
		System.out.println("m1 method of Dad class.");
	}
}
class Son extends Dad
{
	Son()
	{
		//super(); this calls the no arg constructor.
		super(100); //calling the parameterized constructor of parent class. 
	}
}
public class Demo7 {
	
		public static void main(String[] args) 
		{
			Son s1=new Son();
			
			
		}
}
