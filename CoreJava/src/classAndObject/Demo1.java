package classAndObject;

	//creating our own class
	//first letter of the class name should be Capital it is the standard practice.
	class MyHome
	{
		//this is a user defined class 
	}

public class Demo1 
{
		/* Q:what is class?
		 * A:class is a short form of word classification,
		 *  class is a blue Print, Class is a classification of Properties(variables) and Functions(methods).
		 *
		 * Q:what is Object?
		 * A:Object is a copy of class, or instance of a class.
		 *
		 * class and object imagination example in real life
		 * lets assume we are constructing a building for our home,
		 * we construct building according to the blue print which contains every details of construction building,
		 * by copying this blueprint we can build a building in real life.
		 * we can also build  multiple buildings by using this blueprint.
		 * so here we can say Class is a blueprint and building is Object which is a copy of the blueprint(class).
		 * 
		 * class is created using "class" keyword.
		 * and Object is created using "new" keyword.
		 * 
		 * we create copy of the class or object of a class in main method.
		 * 
		 */
	
	public static void main(String[] args) 
	{
		//new MyHome();//object of class is created 
		//to reuse this object of class we store it in a variable which is class type.
		MyHome home=new MyHome();//here home is the reference variable of class type. non primitive data type.
		System.out.println(home);//here it prints the address of the object.
		
		//reference variable holds the address of the object.
	}
}

	







	
	
	
	
	
	



