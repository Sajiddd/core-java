package interFace;

public class Tv implements Remote 
{
	boolean isOn=false;
	
	public void tvPowerOnOff()
	{
		if(isOn)
		{
			System.out.println("Tv is ON!!! so making it OFF");
			isOn=false;
		}
		else
		{
			System.out.println("Tv is OFF!!! so making it ON!!! Welcome to Sony TV! ding ding ding...Music ");
			isOn=true;
		}
	}

}
