package stringContinued;

public class Demo7 
{
	public static void main(String[] args) {
		
		//swapping first and last word of the given string.
		String name="am i who";//after swap who i am.
		
		String[] allWords = name.split(" ");
		System.out.println("before swapping ");
		for(String s:allWords)
		{
			System.out.println(s);
		}
		System.out.println("===================");
		String firstElement = allWords[0];
		int size=allWords.length;
		String lastElement = allWords[size-1];
		
		allWords[size-1]=firstElement;
		allWords[0]=lastElement;
		
		System.out.println("after swapping ");
//		for(String s:allWords)
//		{
//			System.out.println(s);
//		}
		//instead of for loop to print, we can use String join function also to print
		/*String join is the opposite of split() method.
		 * it takes the array as argument and joins it and prints it.
		 */
		String s1=String.join(" ", allWords);
		System.out.println(s1);
	}
}
