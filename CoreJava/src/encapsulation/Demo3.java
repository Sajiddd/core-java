package encapsulation;
import java.util.Scanner;

class BankAccount
{
	 private int AccountNumber;
	 private int balance;
	
	BankAccount(int AccountNumber,int balance)
	{
		this.AccountNumber=AccountNumber;
		this.balance=balance;
	}
	
	public boolean ValidateUser()
	{
		System.out.println("Enter your pin to Validate User ");
		Scanner sc=new Scanner(System.in);
		int pin=sc.nextInt();
		sc.close();
		if(pin==123)
		{
			System.out.println("Valid User...");
			return true;
		}
		else 
		{
			System.out.println("Invalid User...");
			return false;
		}
	}
	public void checkBalance()
	{
		if(ValidateUser())
		{
			System.out.println("Account Number "+AccountNumber);
			System.out.println("Account Balance "+balance);
		}
		else
		{
			System.out.println("Invalid User ");
		}
	}
	
	//method to withdraw balance.
	public void withDrwal(int howMuch)
	{
		if(howMuch<=balance)
		{
			balance=balance-howMuch;
			System.out.println("WithDrawl of Rupees "+howMuch);
			System.out.println("Remainig Balance "+balance);
		}
		else
		{
			System.out.println("WithDrawl Request Amount: "+howMuch);
			System.out.println("Insufficient Balance: "+balance);
		}
	}
}

class Customer
{
	public static void main(String[] args) 
	{
		BankAccount sajid=new BankAccount(67,2000);
		sajid.checkBalance();
		//sajid.withDrwal(2500);
	}
}
public class Demo3 
{
	
}
