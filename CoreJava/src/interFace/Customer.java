package interFace;

public class Customer 
{
	public static void main(String[] args) {
		
		//up-casting car object to interface car
		Car car=new CompleteCar();
		car.color();
		car.engine();
		car.tyers();
	}
}
