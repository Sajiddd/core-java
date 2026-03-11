package interFace;

public class TvUser 
{
	public static void main(String[] args) {
		
		//creating the object of Tv class and calling its methods.
//		Tv tv=new Tv();
//		tv.tvPowerOnOff();
//		tv.tvPowerOnOff();
		
		//creating reference variable of interface and up casting child class tv to interface.
		Remote r1=new Tv();//Auto up-casting
		r1.tvPowerOnOff();//making tv on
		r1.tvPowerOnOff();//making tv off.
		
		/*Note: after Up casting, converting child type to parent type 
		 * if we call a method which is present in both child and parent 
		 * then child class method will execute because of method overriding .
		 * child class can be up casted to parent class or parent Interface.
		 */
	}
}
