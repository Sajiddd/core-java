package methods;

class L
{
	/* 
	 * Method resolution:
	 * when we create a methods with same name but different argument list,
	 * if we call the method, then compiler will decide which method to execute 
	 * based on the matching argument list,
	 * this process is called as Method resolution.
	 * 
	 * Polymorphism:
	 * "poly" means "many","morphism" means "forms", so it means "one name" with "many forms".
	 *  method Overloading is an example for Polymorphism.
	 * 
	 */
	static void printMsg(String s)
	{
		System.out.println(s);
	}
	
	static void printMsg(int n)
	{
		System.out.println(n);
	}
	
	static void printMsg(boolean b)
	{
		System.out.println(b);
	}
}

public class Demo12 {
	
	public static void main(String[] args) 
	{
		//calling the methods 
		L.printMsg(20);
		L.printMsg("sajidali");
		L.printMsg(true);
		
		byte b=10;
		L.printMsg(b);//here auto widening happens for primitive data type.
		/*
		 * first compiler will look for the exact match for byte argument,
		 * if it dose'nt matches with the exact match then the compiler performs auto widening.
		 * compiler will promote(convert) byte type to int type automatically.
		 * which is also known as Auto widening.
		 */
	}
}
