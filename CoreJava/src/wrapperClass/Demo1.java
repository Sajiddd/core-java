package wrapperClass;

public class Demo1
{
	public static void main(String[] args) 
	{
		/* Wrapper class:
		 * in java for every primitive data type we respective object type,
		 * converting primitive data type to object type, they are called as of wrapper class.
		 * means storing the primitive type values in the object. is called as wrapping.
		 * byte, short, int ,long, float, double, char, boolean.
		 * 
		 * converting primitive type to object type is called boxing.
		 * converting object type to primitive type is called as UnBoxing.
		 */
		
		//Examples
		byte b=10;
		Byte b1 = Byte.valueOf(b);//converting primitive type to Object type. boxing.
		System.out.println(b1);
		byte b2=b1.byteValue();//converting object type to primitive type. 
		System.out.println(b2);
		
		short s=20;
		Short s1=Short.valueOf(s);//converting primitive type to Object type. boxing.
		System.out.println(s1);
		
		int i=30;
		Integer i1=Integer.valueOf(i);
		System.out.println(i1);
		int i2=i1.intValue();//converting object type to primitive type int is called UnBoxing.
		System.out.println(i2);
		
		System.out.println("==============");
		//converting primitive type to object type directly is called as auto boxing.
		Integer i3=40;
		System.out.println(i3);
		//converting object type to primitive type directly is called as auto UnBoxing. 
		int i4=i3;
		System.out.println(i4);
		
		long l=9449883786l;
		Long l2=Long.valueOf(l);
		System.out.println(l2);
		
		float f=30.91f;
		Float f1=Float.valueOf(f);
		System.out.println(f1);
		
		double d=90.90;
		Double d1=Double.valueOf(d);
		System.out.println(d1);
		
		char c='s';
		Character c1=Character.valueOf(c);
		System.out.println(c1);
		
		boolean bl=true;
		Boolean bl1=Boolean.valueOf(bl);
		System.out.println(bl1);
	}
}
