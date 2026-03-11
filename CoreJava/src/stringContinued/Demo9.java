package stringContinued;

public class Demo9 
{
	public static void main(String[] args) 
	{
		//wap to print the second letters of the given string
		String name="sajidalimnadaf";
		char[] allCharacters=name.toCharArray();
		
		for(int i=1;i<allCharacters.length;i+=2)
		{
			System.out.print(allCharacters[i]);
			
		}
	}
}
