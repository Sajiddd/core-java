package encapsulation;

class Rd
{
	private int rdNumber;
	private int monthlyInstallment;
	private int balance=0;
	
	Rd(int rdNumber, int monthlyInstallment)
	{
		this.rdNumber=rdNumber;
		this.monthlyInstallment=monthlyInstallment;
	}
	
	//method that takes amount as input validates if it is equal to monthly installment or not
	//if yes then update the balance if no display insufficient fund error msg.
	public void deposit(int input)
	{
		if(input>=monthlyInstallment)
		{
			//add the amount to balance update the balance
			balance=balance+input;
			System.out.println("successfully added amount "+input+" to the account");
			
		}
		else
		{
			System.out.println("InSufficient balance, enter minimum monthly installment 500");
		}
	}
	
	public void checkBalance()
	{
		System.out.println("updated balance is: "+ balance);
	}
}
public class Demo9 
{
	public static void main(String[] args) {
		
		Rd rd=new Rd(123,500);// i am deciding monthly installment here as 500.
		rd.deposit(600);
		rd.checkBalance();
	}
	
}
