package stringContinued;

public class Demo10 
{
	public static void main(String[] args) {
		
		//wap to print the words in the given string in ascending order.
		
		String s1="hello sajid";
		System.out.println("Before String: "+s1);
		char[] allcharacters=s1.toCharArray();
		
		for(int i=0;i<allcharacters.length;i++)
		{
			for(int j=i+1;j<allcharacters.length;j++)
			{
				if(allcharacters[i]>allcharacters[j])
				{
					char temp;
					temp=allcharacters[i];
					allcharacters[i]=allcharacters[j];
					allcharacters[j]=temp;
				}
			}
		}
		System.out.println("After arranging string in Ascending oredr.");
		for(char characters:allcharacters)
		{
			System.out.print(characters);
		}
	}
}
