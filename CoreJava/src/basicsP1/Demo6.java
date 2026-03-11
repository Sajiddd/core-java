package basicsP1;

public class Demo6 
{
	public static void main(String[] args) 
	{
		//printing a message 3 times using for loop.
		System.out.println("printing a message 3 times using for loop.");
		for(int i=1;i<=3;i++)
		{
			System.out.println("hi sajid ali");
		}
		System.out.println("================");
		
		System.out.println("printing index values of for loop");
		for(int i=0;i<3;i++)
		{
			System.out.println(i);
		}
		
		System.out.println("================");
		
		//printing bye message using reverse for loop.
		System.out.println("printing bye message using reverse for loop.");
		for(int i=3;i>=1;i--)
		{
			System.out.println("bye");
		}
		System.out.println("================");
		
		//printing 10 to 1 reverse for loop.
		System.out.println("printing 10 to 1 using reverse for loop.");
		for(int i=10;i>=1;i--)
		{
			System.out.println(i);
		}
		
		System.out.println("=================");
		
		//printing Ascci values of A to Z.
		System.out.println("printing Ascci values of A to Z.");
		char c='A';
		System.out.println(c);
		//converting character to int type
		int i=c;//Auto widening.
		System.out.println("Ascii value of A is "+i);//65
		
		char ch='Z';
		System.out.println(ch);
		
		//converting char type to int type.
		int j=ch;
		System.out.println(j);
		System.out.println("Ascii value of Z is "+j);//90
		
		//printing Ascci values of A to Z using for loop.
		System.out.println("printing Alphabets A to Z using Ascci values and for loop.");
		for(int k=65;k<=90;k++)
		{
			//converting int type to char type.
			char chr=(char)k;//narrowing, converting int to char type.
			System.out.println(chr);
		}
		
		// printing ascci values of A to Z
		System.out.println("printing ascci values of A to Z");
		for(char a='A';a<='Z';a++)
		{
			//convert char type to int type.
			int m=a;
			System.out.println("Ascii value of "+a+" is "+m);
		}
		
		
		
		
		
		
	}
}
