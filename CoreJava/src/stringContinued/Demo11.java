package stringContinued;

public class Demo11 
{
	public static void main(String[] args) 
	{
		//count the number of occurrences of letters in a given string.
		
//		int count=0;
//		String msg="";
//		for(int i=0;i<str.length();i++)
//		{
//			char ch1=str.charAt(i);
//			for(int j=i+1;j<str.length();j++)
//			{
//				char ch2=str.charAt(j);
//				if(ch1==ch2)
//				{
//					count++;
//					msg="letter has occurence";
//				}
//				else
//				{
//					msg="letter has no occurence";
//				}
//			}
//		}
//		System.out.println(count);
//		System.out.println(msg);
		
		String str="helloworld";
		for(int i=0;i<str.length();i++)
		{
			char ch1=str.charAt(i);
			int count = 0;
			for(int j=0;j<str.length();j++)
			{
				char ch2=str.charAt(j);
				if(ch1==ch2)
				{
					count++;
				}
			}
			
			if(count>1)//printing more than one occurrence
			{
				System.out.println(ch1+""+count);
			}
		}
		
//		String str = "hello";
//
//		for (int i = 0; i < str.length(); i++) {
//		    char ch = str.charAt(i);
//		    int count = 0;
//
//		    for (int j = 0; j < str.length(); j++) {
//		        if (str.charAt(j) == ch) {
//		            count++;
//		        }
//		    }
//
//		    System.out.println(ch + " = " + count);
//		}
			

	
}
	
}
