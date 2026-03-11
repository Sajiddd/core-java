package interFace;

public class UsersTV 
{
	/*runtime poly-morphism.
	 * customerSupport() method's argument is the example for runtime poly-morphism. 
	 * execution happens based on the methods argument.
	 * method resolution happens at the runtime so it is called as run time poly-morphism.
	 */
	void customerSupport(FireTvRemote tv)
	{
		tv.powerOnOff();
		tv.changeChannel();
	}
	
	public static void main(String[] args) {
		
		UsersTV userstv=new UsersTV();
		
		FireTvRemote firetv=new LGtv();
		userstv.customerSupport(firetv);
		
		FireTvRemote firetv2=new SonyTV();
		userstv.customerSupport(firetv2);
	}
}
