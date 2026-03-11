package encapsulation;


class A1
{
	private int i=10;
	
	public void getValue()
	{
		System.out.println(i);
	}
}

class B
{
	public static void main(String[] args) {
		
		A1 a1=new A1();
		a1.getValue();
	}
}
public class Demo2 
{
	
}
