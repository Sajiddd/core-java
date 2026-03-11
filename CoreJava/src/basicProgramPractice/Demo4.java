package basicProgramPractice;

public class Demo4 {
		
	public static void main(String[] args) {
			
			int[] a= {10,20,30,40,50,40,30};
			int num=30;
			int count=0;
			for(int i=0;i<a.length;i++)
			{
				if(a[i]==num)
				{
					count++;
					System.out.println("index is "+i);
				}
			}
			
//			if(count==1)
//			{
//				System.out.println(num+" number of occurence is "+count);
//			}
//			else if(count>=2)
//			{
//				System.out.println(num+" number of occurence is more than twice "+count);
//			}
//			else
//			{
//				System.out.println(num+" number not present ");
//			}
			
			//lets try this with switch case.
			switch(count)
			{
				case 1: 
						System.out.println(num+" number of occurence is "+count);
						break;
				
				case 2: 
						System.out.println(num+" number of occurence is more than twice "+count);
						break;
						
				default: 
						System.out.println(num+" number not present in array.");
			}
			
	}
}
