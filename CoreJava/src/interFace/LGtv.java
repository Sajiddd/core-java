package interFace;

public class LGtv implements FireTvRemote
{

	@Override
	public void powerOnOff() 
	{
		System.out.println("LGTV is ON! ");
	}

	@Override
	public void changeChannel() 
	{
		System.out.println("change channel of LGTV ");
		
	}
	
}
