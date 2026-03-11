package basicsP2;

import java.util.Scanner;

public class Demo5 {
	
	public static void main(String[] args) {
			/*when to use while loop? 
			 * Answer: when we don't know the number of iterations,
			 * when user want to decide to stop the execution.
			 * 
			 * condition is checked at the entry level, by default condition is always true.
			 */
		//accept two numbers from user, print their sum. repeat this task until user says to stop.
		//here we have to repeat this task until user wants to stop the task, 
		//so here we don't know the no.of iterations so we go with While loop.
			
			Scanner sc=new Scanner(System.in);
			while(true)
			{
				System.out.println("Enter two numbers ");
				System.out.println("Enter first number ");
				int n1=sc.nextInt();
				System.out.println("Enter second number ");
				int n2=sc.nextInt();
				int sum=n1+n2;
				System.out.println("sum of the numbers is "+sum);
				System.out.println("Do you want to Continue? press: 1 for YES and Press: 0 to Quit");
				int choice=sc.nextInt();
				if(choice==0)
				{
					break;
				}
			}
			sc.close();
		
	}
}
