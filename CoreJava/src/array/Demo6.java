package array;

public class Demo6 
{
	public static void main(String[] args) {
		/*jagged array: the array which has different no.of columns for each row.
		 * in array specifying column size not mandatory.
		 */
		
		String[][] a=new String[2][]; //row size is 2 with no column.
		a[0]=new String[1];//this means add 1 column to first row.
		a[0][0]="agra";
		
		a[1]=new String[2];//adding two columns to second row.
		a[1][0]="gokak";
		a[1][1]="bangalore";
		
		int row=a.length;
		for(int i=0;i<row;i++)
		{
			int col=a[i].length;
			for(int j=0;j<col;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}
}
