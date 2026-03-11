package encapsulation;

class RD
{
	private int rd_Number;
	private int balance=0;
	private final int rd_Amount=500;
	private int addRdAmount;
	
	RD(int rd_Number, int addRdAmount)
	{
		this.rd_Number=rd_Number;
		this.addRdAmount=addRdAmount;
		
	}
	
	public void deposit(int amount)
	{
		System.out.println("your rd number is: "+rd_Number);
		System.out.println("your entered rd amount is "+amount);
		//minimum rd amount should be 500.
		if(amount>=rd_Amount)
		{
			balance=balance+amount;//updating the balance amount.
			System.out.println("successfully added "+amount+" amount to rd amount");
			
		}
		else
		{
			System.out.println("entered insufficient rd amount.");	
			System.out.println("rd amount should be minimum: "+rd_Amount);
			System.out.println("fund not added.");
		}
	}
	
	public void checkBalance()
	{
		System.out.println("entered Rd Amount is: "+addRdAmount);
		System.out.println("Updated Account balance is: "+balance);
		
	}
}
public class Demo8
{
		public static void main(String[] args) {
			
			RD rd=new RD(67,500);
			rd.checkBalance();
	
			
		}
}
