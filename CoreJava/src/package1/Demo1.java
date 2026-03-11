package package1;

import package2.Demo2;



/* we can access or create an object of class which has same name present in different package 
 * using two ways:
 * 1. using "import" statement.
 * 2. using fully qualified class name F Q C N.
 * 
 */
public class Demo1 
{
	public static void main(String[] args) 
	{
		//creating a object of Demo2 class present in same package.
//		Demo2 d1=new Demo2();
//		d1.m1();
		
		//creating object of class Demo2 present in different package. using "import" statement.
//		Demo2 d2=new Demo2();
//		d2.m1();
		//creating object of Demo2 class present in different package2 using FQCN
//		package2.Demo2 d3=new package2.Demo2();
//		d3.m1();
	}
}
