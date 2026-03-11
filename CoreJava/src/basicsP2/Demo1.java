package basicsP2;

public class Demo1 {

		public static void main(String[] args) {
			/*for loop
			 * for(initialization section; condition section; increment/decrement section)
			 * {
			 *		body of for loop.
			 * }
			 * all the three sections in for loop are optional,
			 * for loop work flow,
			 * initialization happens for only once,
			 * control moves to condition section, checks the condition if the condition is true
			 * then body of the for loop is executed, after this control moves to Incre/decrement section,
			 * i value is incremented or decremented by 1, after this control moves to condition section,
			 * again control checks the condition, and again the for loop body is executed, 
			 * control comes out of the for loop or stops executing the for loop body only if the 
			 * condition becomes false.
			 * once the condition becomes false control comes out of the for loop.
			 * 
			 * 
			 */
			//for loop syntax with example.
			int i=1;
			for(i=1;i<=10;i++)
			{
				System.out.println(i);
			}
			
			System.out.println("printing 10 to 1 descending order reverse for loop.");
			int j=10;
			for(j=10;j>=1;j--)
			{
				System.out.println(j);
			}
		}
}
