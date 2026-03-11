package collection;

import java.util.Vector;

public class Demo12 
{
	public static void main(String[] args) 
	{
		/* Vector:
		 * is legacy class of java. legacy means old
		 * it allows one thread at a time. multi-threading is not allowed
		 */
		
		Vector<String> vector= new Vector<String>();
		vector.addElement("sajid");
		vector.addElement("ali");
		vector.addElement("nadaf");
		System.out.println(vector);
	}
}
