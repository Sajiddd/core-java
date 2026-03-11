package array;

public class Demo5 
{
	public static void main(String[] args) 
	{
		//Two dimensional array.
		/*creating an array and storing details of 2 employee's
		 * with details such as "id" "name" and "location".
		 *  no.of employee's 2 means 2 rows and no.of details 3 means 3 columns. 
		 */
		String[][] emp=new String[2][3]; //no.of rows 2, no.of columns 3.
		emp[0][0]="A1";
		emp[0][1]="Sajid";
		emp[0][2]="Gokak";
		
		emp[1][0]="A2";
		emp[1][1]="Srk";
		emp[1][2]="delhi";
		
		/*their are two index values one for row and one for column,
		 * so because of this reason for two dimensional array we use nested for loop to print the content of the array.
		 * 
		 */
//		for(int i=0;i<=1;i++)
//		{
//			for(int j=0;j<=2;j++)
//			{
//				System.out.println(i+" "+j);
//			}
//		}
//		
//		for(int i=0;i<=1;i++)
//		{
//			for(int j=0;j<=2;j++)
//			{
//				System.out.print(emp[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		//improved version of nested for loop to print two dimensional array values.
		//length function returns the size of the given row not its index.
		int row=emp.length;
		for(int i=0;i<row;i++)
		{
			//if you give the row number and find the length it will give you no.of columns in that specific row.
			int col=emp[i].length;
			for(int j=0;j<col;j++)
			{
				System.out.print(emp[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
