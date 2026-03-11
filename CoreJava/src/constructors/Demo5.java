package constructors;

class Car
{
	/* Constructor Overloading:
	 * constructor with same name with different argument list is called as constructor overloading.
	 * rules to follow to perform constructor overloading.
	 * 1. number of Argument list should be different.
	 * 2. data type of arguments should be different.
	 * 3. sequence or order of the arguments should be different.
	 */
	
	String name1;
	int id1;
	Car()
	{
		name1="BMW";
		id1=67;
	}
	
	Car(String name)
	{
		name1=name;
	}
	//number of Argument list should be different.
	Car(String name, int id)
	{
		name1=name;
		id1=id;
	}
	//sequence or order of the arguments should be different
	Car(int id,String name)
	{
		id1=id;
		name1=name;
	}
	//data type of arguments should be different.
//	Car(int id,int slno)
//	{
//		
//	}
//	
//	Car(int slno, int id)
//	{
//		
//	}
	
	
}

public class Demo5 
{
	
	public static void main(String[] args) {
		
			System.out.println("Constructor Overloading");
			Car c1=new Car();
			System.out.println(c1.id1);
			System.out.println(c1.name1);
			
			System.out.println("calling single parameterized constructor");
			Car c2=new Car("Ferrari");
			System.out.println(c2.name1);
			
			System.out.println("calling two parameterized constructor");
			Car c3=new Car("Lamborghini",6767);
			System.out.println(c3.id1);
			System.out.println(c3.name1);
			
			
	}
}
