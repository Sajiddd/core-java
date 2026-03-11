package encapsulation;
/* Encapsulation: Wrapping the data(variable) with methods as a single unit is called as Encapsulation.
 * Hiding the Data from Direct access and Giving indirect Access to the User.
 * 
 * or process of binding data with method is called as Encapsulation.
 * 
 * objective of Encapsulation: to hide data from direct access and give an indirect access to the user 
 * because of security purpose.
 * 
 * three steps to perform Encapsulation:
 * 1. declaration of variable as private
 * 2. initialization of variable through constructor
 * 3. Utilization of variable using getters or setters methods.
 */
class A
{
	private int i; //declaration
	
	A(int i)//Initialization
	{
		this.i=i;
	}
	
	void getValue()//utilization
	{
		System.out.println(i);
	}
	
}



public class Demo1 
{
	public static void main(String[] args) {
		A a1=new A(10);
		//a1.i=20;//we cannot access private variable i direclty here because of encapsulation.
		a1.getValue();//accessing variable through method which is indirect access.
	}
	
	
	
}
