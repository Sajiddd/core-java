package interFace;

/* Abstract class: means incomplete class.
 * class which has missing or at least one missing interface method is called as Abstract class.
 * class which has overridden all the interface methods is called as complete class. or concrete class.  
 * 
 * if we want to override, not all the methods of interface
 *  but only some selective methods of interface in class 
 * then the class should be declared as abstract class.
 * 
 * note: we cannot create a object of abstract class, but we can create a reference variable of it.
 * we create object of complete class. where all the interface methods are over-riden.
 */
public abstract class CarLevel1 implements Car 
{
	public void color()
	{
		System.out.println("car has got black colour ");
	}
}
