package inheritance;
/* Super(): this is a keyword used to call parent class constructor,
 * Note: this() and Super() both should be only used inside constructor,
 * if we use these outside constructor then compiler will throw error.
 * 
 * 
 *  Super() calls the no arg or default constructor of parent class.
 *  when we extend a class and if we don't specify super(),
 *  then compiler will call automatically the default parent class constructor.
 *  
 *  if we specify parameters inside super(10) then it will call parameterized constructor of parent class.
 */

class J
{
	int i=50;
	
	J(int j)
	{
		i=j;
	}
	void m1()
	{
		System.out.println(i);
	}
}

class K extends J
{
	K()
	{
		super(10);
	}
}

public class Demo6 
{
		public static void main(String[] args) {
			
			K k1=new K();
			System.out.println(k1.i);
			
		}
}
