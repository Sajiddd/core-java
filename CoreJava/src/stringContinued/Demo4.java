package stringContinued;

public class Demo4 
{
	public static void main(String[] args) 
	{
		//print the sum of the digits present in String 
		//given string
		String str="page 12 of 32";
		
//		char ch='9';
//		int i=ch;
//		System.out.println(i);//ascii values of character '0':48 and '9': 57
		
		char[] ch=str.toCharArray();
		
		int sum=0;
		for(char c:ch)
		{
			if(c>='0' && c<='9')
			{
				int i=c-48;
				//sum=sum+i;
				sum+=i;
			}
		}
		System.out.println("sum of the numbers present in given string is : "+sum);
	}
}
