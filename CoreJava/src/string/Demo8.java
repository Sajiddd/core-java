package string;

public class Demo8 
{
	public static void main(String[] args) {
		
		//print the reverse of the string TCS
		String name="TCS";
		
		//using String buffer class and its methods
		StringBuffer name2=new StringBuffer("TCS");
		System.out.println(name2.reverse());
		
		//using reverse for loop
		System.out.println("=========");
		for(int i=name.length()-1;i>=0;i--)
		{
			System.out.println(name.charAt(i));
		}
		
		//using toCharArray method.
		System.out.println("==============");
		char[] ch=name.toCharArray();
		for(int i=ch.length-1;i>=0;i--)
		{
			System.out.println(ch[i]);
		}
		
		System.out.println("===============");
		//int i=100, int j=200; concatenate two integers and print. 100200
		int i=100;
		int j=200;
		//anything we concatenate with string becomes the string.
		System.out.println(i+""+j);
		//or
		System.out.println(""+i+j);
		//or
		String res = ""+i+j;
		System.out.println(res);
		//or
		System.out.println("using string buffer");
		StringBuffer b1=new StringBuffer();
		b1.append(i);
		b1.append(j);
		System.out.println(b1);
		
		System.out.println("using string builder");
		StringBuilder b2=new StringBuilder();
		
		b2.insert(0,j);
		b2.insert(0,i);
		System.out.println(b2);
		
	}
}
