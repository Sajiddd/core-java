package inheritance;

/* Every class in java by default extends Object class,
 * Object class is the super most class in java.
 * 
 * if we don't write extends keyword
 * then compiler will automatically and internally writes the default constructor and extends keyword,
 * and adds internally the Super(); statement. which calls the parent Object class. 
 * 
 * interview Question on toString() method.
 * 
 * what is toString()? Ans: it is a method. 
 *  where it is present? Ans: it is present in Object class.
 * what it returns? Ans: it returns the address of the object(hash code) in string format.
 * System.Out.println();-->> println method uses toString() method,
 * or calls toString() method to print non primitive data type argument.
 * 
 */
class A2
{
//	A2()
//	{
//		super(); this statement is calling Object class Internally.
//	}
}

class B2 extends A2
{
	B2()
	{
		super();//calling the A2 parent class constructor. 
	}
}


public class Demo10 
{
	public static void main(String[] args) 
	{
		B b1=new B();
		/* when we try to print non primitive type data like object
		 * println method internally calls toString() of object class 
		 * that returns the address of the object.
		 * 
		 */
		System.out.println(b1);
		//returns inheritance.B@6e2c634b

	}
}
