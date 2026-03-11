package basicsP2;

import java.util.Scanner;

public class Demo4 {
	
	public static void main(String[] args) {
			
		//accept two numbers from user, print their sum. repeat this task for 3 times.
		//here we have to repeat this task for 3 times so we know the number of iterations is 3.
		//we know the no.of iterations so we go with for loop.
			
			Scanner sc=new Scanner(System.in);
			for(int i=1;i<=3;i++)
			{
				System.out.println("Task"+i);
				System.out.println("start");
				System.out.println("Enter Two Numbers ");
				System.out.println("Enter First number ");
				int num1=sc.nextInt();
				System.out.println("Enter Second Number ");
				int num2=sc.nextInt();
				int sum=num1+num2;
				System.out.println("Sum of the Numbers "+sum);
				System.out.println("------------------------");	
			}
			sc.close();
			
			
		
		
		
		
		
		
		
		
		
		
	}
}
