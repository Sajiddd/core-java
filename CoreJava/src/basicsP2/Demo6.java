
package basicsP2;

import java.util.Scanner;

public class Demo6 {
		/*do while loop,
		 * we use do while loop when we don't know the number of iterations,
		 * and when the user want to decide when to stop the the execution.
		 * we use do while loop when we want to run set of code for at least once, and then decide to quit.
		 * condition is checked at the exit level.
		 * Specifying ";" at the end of do while loop is mandatory.
		 * 
		 * 
		 * its a best practice to use do while loop whenever we don't know the number of iterations,
		 * and whenever the user want to decide the execution, go for do while loop its a correct method to display
		 * or execute the code for at least once and then decide to re run or end execution.
		 */
		//example for do while loop.
		public static void main(String[] args)
		{
				System.out.println("Start");
				Scanner sc=new Scanner(System.in);
				int choice;
				do
				{
					System.out.println("Enter two numbers");
					System.out.println("Enter first number ");
					int n1=sc.nextInt();
					System.out.println("Enter second number ");
					int n2=sc.nextInt();
					int sum=n1+n2;
					System.out.println("sum of the numbers is "+sum);
					System.out.println("Do you want to Continue? press: 1 to Continue, Press: 0 to Quit.");
					choice=sc.nextInt();
				}while(choice==1);
				System.out.println("Execution Over ");
				sc.close();
		}
	
}
