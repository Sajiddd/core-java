package interFace;

/*Interview question:
 * inside final class can we have abstract method?
 * answer is NO.
 * because, if we have at least one abstract method in a class 
 * then we declare that class as a abstract class 
 * and "final abstract class", class declaration is a illegal combination.
 * we will end up with error
 * "class can have either final or abstract, not both"
 * 
 * public final abstract class Demo2 //error line
	{
		abstract void m1();
	}
 */
public final class Demo2 
{
	public static void main(String[] args) {
		
	}
}
