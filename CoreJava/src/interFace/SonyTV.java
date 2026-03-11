package interFace;

public class SonyTV implements FireTvRemote
{

	@Override
	public void powerOnOff() 
	{
		System.out.println("SonyTV is ON! ");
	}

	@Override
	public void changeChannel() 
	{
		System.out.println("SonyTv change channel ");
	}

}
