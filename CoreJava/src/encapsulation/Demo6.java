package encapsulation;
/*create A rectangle class which stores its dimensions and prints it.
 * 
 */

class Rectangle
{
	private int length;
	private int width;
	
	Rectangle( int length,int width)
	{
		this.length=length;
		this.width=width;
		
		
	}
	
	public int getRectangleWidth()
	{
		return width;
	}
	
	public int getRectangleLength()
	{
		return length;
	}
	
	public int getDimensions()
	{
		return length*width;
	}
}
public class Demo6 
{
	public static void main(String[] args) 
	{
		System.out.println("Rectangle Dimensions ");
		Rectangle r1=new Rectangle(10, 20);
		int rectWidth=r1.getRectangleWidth();
		System.out.println("Rectangle width "+rectWidth);
		
		int rectLength=r1.getRectangleLength();
		System.out.println("Rectangle Length "+rectLength);
		
		int dimensions=r1.getDimensions();
		System.out.println("Area "+dimensions);
	}
}
