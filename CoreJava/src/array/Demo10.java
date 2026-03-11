package array;

public class Demo10
{
	public static void main(String[] args) 
	{
		//two dimensional array
		String[][] names=new String[2][2];
		names[0][0]="sajid";
		names[0][1]="wajid";
		names[1][0]="ali";
		names[1][1]="nadaf";
		
		for(int i=0;i<names.length;i++)
		{
			for(int j=0;j<names.length;j++)
			{
				System.out.print(names[i][j]+" ");
			}
			System.out.println();
		}
	}
}
