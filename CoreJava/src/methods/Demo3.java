package methods;

class C
{
	
	//developing a method that returns sum of two given numbers.
	static int addNumbers(int i, int j)
	{
		int res=i+j;
		return res;
	}
	
}
public class Demo3 {
		
	public static void main(String[] args) {
		
		int v=C.addNumbers(30,20);
		System.out.println(v);
	}
}
