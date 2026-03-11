package basicsP1;

public class Demo5 
{
	public static void main(String[] args) 
	{
		/* Type casting: converting one data type to another data type is called as type casting.
		 * 
		 * Widening.
		 * converting smaller data type to bigger data type is called as Widening.
		 * this conversion happens automatically so it is called as Auto widening,
		 * if we specify the conversion explicitly then it is called as Explicit Auto widening.
		 * for auto widening no need to specify explicit conversion.
		 */
		//example for auto widening.
			byte b=10;
			System.out.println(b);
			//converting byte to short
			short s=b;
			System.out.println(s);
			//converting short to int
			int i=(int)s; //Explicit Auto widening.
			System.out.println(i);
			//converting int to long.
			long l=i;
			System.out.println(l);
			System.out.println("========================================");
			//can we convert long to double?
			long L=7019445967l;
			double d=L;
			System.out.println(d);
	
			/*converting bigger data type to smaller data type is called as Narrowing.
			 * narrowing should be done by specifying explicit condition.
			 * for narrowing specifying explicit condition is mandatory. 
			 */
			
			// converting int to short (converting bigger data type to smaller data type)
			int j=20;
			short s1=(short)j; //explicit Narrowing.
			System.out.println(s1);
			
			//short to byte.
			byte b1=(byte)s1; 
			System.out.println(b1);
			
			//for final variable initialization is allowed but assignment is not allowed, 
			//assignment means, after initializing the value in variable,
			//assigning any value second time onwards is called as assignment. 
			final int k;
			k=10;
			System.out.println(k);
			//k=20; we cannot  change the value of final variable.
			
			
	}
}
