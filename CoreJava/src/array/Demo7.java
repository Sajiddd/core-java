package array;

public class Demo7
{
	public static void main(String[] args) 
	{
		//creating 2D Array (Table format)
		String[][] a=new String[3][3];//rows represent no.of employees and columns represent their specific details.
		
		//initializing the array values.
		//first row and columns
		a[0][0]="A1";//employee id.
		a[0][1]="SAJID";//employee name 
		a[0][2]="GOKAK";//employee location.
		
		//second row and columns.
		a[1][0]="A2";
		a[1][1]="SRK";
		a[1][2]="DELHI";
		
		//third row and columns.
		a[2][0]="A3";
		a[2][1]="Dhoni";
		a[2][2]="RANCHI";
		
		//printing the values of the 2d array using nested for loop.
		//we should always use "<" in nested for loop because index starts from "0" and ends with size-1.
		for(int i=0;i<a.length;i++)//a.length returns number of rows, size of rows.
		{
			
			for(int j=0;j<a[i].length;j++)//a[i].length returns number of columns, size of columns  
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	
	}
}
