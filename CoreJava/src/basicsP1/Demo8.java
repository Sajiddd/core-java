package basicsP1;

public class Demo8 {
	
	public static void main(String[] args) {
		
		//nested for loop
		System.out.println("nested for loop");
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++) //note: till the complete execution of inner for loop control will not go to outer forloop.
			{
				System.out.println(i+" "+j);
			}
		}
		
		System.out.println("==============");
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++) //note: till the complete execution of inner for loop control will not go to outer forloop.
			{
				System.out.println(i+" "+j);
				if(i==j)
				{
					break;
				}
			}
		}
	}
}
