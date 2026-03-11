package stringContinued;

public class Demo5 
{
	public static void main(String[] args) {
		
		//wap to search the word present in the string or not. "rain rain go away" find word "go"
//		String sentence="rain rain go away";
//		String expectedWord="way";
//		if(sentence.contains("go"))
//		{
//			System.out.println("string contains the given word : "+expectedWord);
//		}
//		else
//		{
//			System.out.println("String dosen't contain the given word : "+expectedWord);
//		}
//		String msg="not present";
//		String message="rain rain go away";
//		String expectedWord="way";
//		String[] allwords = message.split(" ");
//		
//		for(String word:allwords)
//		{
//			if(word.equals(expectedWord))
//			{
//				msg="present";
//				break;
//			}
//			else
//			{
//				msg="not present";
//			}
//		}
//		System.out.println(msg);
	
		//if the requirement is ignore alphabets case then use equalIgnoreCase method of string class.
		String sentence="rain rain go away";
		String expected="AWAY";
		String msg="";
		String[] allWords=sentence.split(" ");
		for(String word:allWords)
		{
			if(word.equalsIgnoreCase(expected))
			{
				msg="present";
				break;
			}
			else
			{
				msg="not present";
			}
		}
		System.out.println(msg);
	}
}
