package basicProgramPractice;

public class Demo5 {
	
	public static void main(String[] args) {
		//printing the largest number in the array.
		
		int[] a= {10,20,5,40,90,6,7};
		int max=0;
		for(int v:a)
		{
			if(max<v)
			{
				max=v;
			}
		}
		System.out.println(" largest number in the array is "+max);
	}
}
