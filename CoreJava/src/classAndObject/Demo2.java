package classAndObject;

class A
{
	/* Global variable: Any variables declared at the class level are called as Global variable.
	 * Local variable: Any variables declared under main method are called as Local variables.
	 * variables based on data type: primitive and non primitive.
	 * variables based on scope: global and local.
	 * variables based on change of values: final and non final.
	 * variables based on no.of copies: static and non static.
	 * static means single copy, non static means multiple copies.
	 * 
	 * 
	 * to access global and non static member of the class we should create its object,
	 * and using its reference variable we should access it.
	 * 
	 * to access global and static member of the class, we don't need to create its object,
	 * we can directly access it by specifying class name followed by member name.
	 */
	
	//primitive type 
	int i=10;//global, non static, non final.
	static int j=20;//global, static, non final.
	final int k=30;//global, non static, final.
	static final int l=40;//global, final,static.
	
	//non primitive.
	String s1="sajid";//global, non static, non final.
	static String s2="ali" ;//global, static, non final.
	final  String s3=".M.";//global, non static, final.
	static final String s4="Nadaf";//global, final,static.
}

public class Demo2 
{
	
	public static void main(String[] args) 
	{
		//accessing static variables of the class. creating object of the class is not mandatory.
		System.out.println("accessing static variables of the class");
		System.out.println(A.j);//30
		System.out.println(A.l);//40
		System.out.println(A.s2);//returns "ali"
		System.out.println(A.s4);//returns "Nadaf"
		
		//accessing non static members of the class, creating object of the class is mandatory to access non static variables.
		System.out.println("accessing non static variables of the class");
		A a1=new A();
		System.out.println(a1.i);//returns 10
		System.out.println(a1.k);//returns 30
		System.out.println(a1.s1);//"sajid"
		System.out.println(a1.s3);//".M."
		
	}
}
