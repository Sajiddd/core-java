package string;


public class Demo1 
{
		/* String class:
		 * 
		 * 
		 */
	public static void main(String[] args) 
	{
		Demo1 d1=new Demo1();
		System.out.println(d1);//SOP returns address of the object if the input type is Object type.
		
		//SOP returns value present inside the object, beacuse toString() method is overridden in String class.
		String name="sajid";
		System.out.println(name); 
		
		/* String class:
		 * String class is a child class of Object class.
		 * in java every class is a child class of Object class.
		 * SOP if the input is non primitive example object type then it will print the address of the object.
		 * because SOP internally calls the toString() method present in parent object class,
		 * here in object class toString() method returns the address of the object. 
		 * 
		 * but for String its a special case (non primitive) SOP prints the value.
		 * because java people have overridden the toString() method of the object class.
		 * they are returning value instead of address in toString() method.
		 */
	}
}
