package interFace;

/* Points to remember in interface.
 * 
 * Interface: Interface is a list of features(abstract methods).
 * Abstraction: Means Hiding the Implementation details(class details). 
 * Abstract Methods: methods with no body are called as Abstract methods,
 * in interface abstract methods are incomplete methods means without body only declaration of methods,
 * abstract methods are declared in interface, putting semi-colon at the declaration of methods is mandatory.
 * methods with body are called as Concrete methods concrete means details of methods.
 * 
 * In Interface all the methods are defaultly public and abstract.  
 * if we don't specify visibility modifiers and abstract keyword for methods 
 * then by default in interface all the methods are public and abstract.
 * 
 * interface makes (Implementation) Overriding of methods mandatory. 
 * we override all the interface methods in class
 * or we implement all the interface methods in class.
 * for implementing interface methods, class should implement interface,
 * we implement interface in class using "Implements" keyword.
 * when we implement interface in class then (implementation) overriding the interface methods is mandatory. 
 * their is no static, non static, or constructors in interface.
 * we can use upCasting w.r.t interface.
 * 
 * we cannot create the object of interface, because it is incomplete it has only abstract methods.
 * we can only create reference variable of interface,
 * 
 * when we implement interface into class then it becomes inheritance 
 * so now interface is parent and class is its child.
 * interface can extend another interface, allowed.
 * class can implement interface, allowed.
 * class cannot be parent to interface, and interface cannot be child to class.
 * interface cannot implement class. 
 * 
 * 
 */
public interface Remote {

	void tvPowerOnOff();
		
}
