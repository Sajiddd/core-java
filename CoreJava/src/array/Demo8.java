package array;

public class Demo8 {

	public static void main(String[] args)
	{
		//Jagged array.
		//Array which has different no.of columns for each row is called as jagged array.
		String[][] a=new String[3][];//3 rows 
		
		a[0]=new String[1];//this adds 1 column to 1st row.
		a[1]=new String[2];//this adds 2 columns to second row.
		a[2]=new String[3];//this adds 3 columns to third row.
		
		//initializing values to the rows and columns of the jagged array.
		
		a[0][0]="SRK";//first row.
		a[1][0]="SAJID";//second row 1st column
		a[1][1]="DHONI";//second row second column.
		
		a[2][0]="RONALDO";//third row 1st column.
		a[2][1]="GOGGINS";//third row second column.
		a[2][2]="VIKAS";//third row third column.
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		/*	OutPut:
		 *  SRK 
			SAJID DHONI 
			RONALDO GOGGINS VIKAS
		 */
	}

}
