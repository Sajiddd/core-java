package stringContinued;

public class Demo8 
{
	public static void main(String[] args) {
		
		//wap to remove spaces from the given string.
		String name="sajid ali nadaf";
		System.out.println("before removing space: "+name);
		String[] name2=name.split(" ");
		String name3=String.join("",name2);
		System.out.println(name3);
//		String name2 = name.replace(" ","");
//		System.out.println(name2);
		
		char[] characters = name.toCharArray();
		for(char ch :characters)
		{
			if(ch!=' ')
			{
				System.out.print(ch);
			}
		}
		System.out.println();
		
		for(int i=0;i<characters.length;i++)
		{
			if(characters[i]!=' ')
			{
				System.out.print(characters[i]);
			}
		}
	
		
		
		
		
		
		
		
		
	}
}
