package array;

public class Demo9
{
	public static void main(String[] args) 
	{
		//two dimensional array
		String[][] names=new String[2][];
		names[0]=new String[1];
		names[0][0]="A";
		names[1]=new String[2];
		names[1][0]="B";
		names[1][1]="C";
		
		for(int i=0;i<names.length;i++)
		{
			for(int j=0;j<names[i].length;j++)
			{
				System.out.print(names[i][j]+" ");
			}
			System.out.println();
		}
	}
}
