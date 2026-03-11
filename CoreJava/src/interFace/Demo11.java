package interFace;
 
/* illegal combinations in java 
 * abstract final method
 * static final method
 * 
  * if we have at least one abstract method present in class,
  * then that class should be declared as Abstract class.
  * abstract means incomplete class should be incomplete class.
  * or 
  * when we are not overriding all the abstract methods of interface,
  * then we should declare the class as abstract class.
  * 
  * 
  */
public abstract class Demo11 
{
	//final abstract void m1();
	/*final and abstract is a illegal combination,
	 * because if we make a method as both final and abstract,
	 * then final means we cannot override the method,
	 * and abstract means overriding the method is mandatory.
	 * so it is a illegal combination.
	 */
	
}
