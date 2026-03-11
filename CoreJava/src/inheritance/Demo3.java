package inheritance;

/* Hierarchical inheritance:
 * class B and class C both extending same class.
 * 
 * real life example: two sons acquiring behavior of one father.
 * 
 */

class Father
{
	int i=40;
	
	void m1()
	{
		System.out.println(i);
	}
}

class ElderSon extends Father
{
	
	
}

class YoungerSon extends Father
{
	
	
}
public class Demo3 
{
		public static void main(String[] args) 
		{
//			Father f1=new Father();
//			System.out.println(f1.i);
			
			ElderSon s1=new ElderSon();
			System.out.println(s1.i);
			
			YoungerSon s2=new YoungerSon();
			System.out.println(s2.i);
		}
}
