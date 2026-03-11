package collection;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Demo26 
{
	public static void main(String[] args) 
	{
//		ArrayList<String> aListFood=new ArrayList<String>();
//		aListFood.add("A");
//		aListFood.add("B");
//		aListFood.add("B");
//		//compare them and return the duplicate items.
//		int foodCount = aListFood.size();
//		for(int i=0;i<foodCount;i++)
//		{
//			String food1 = aListFood.get(i);
//			for(int j=i+1;j<foodCount;j++)
//			{
//				String food2=aListFood.get(j);
//				if(food1.equals(food2))
//				{
//					System.out.println("duplicate food item ");
//				}
//				else 
//				{
//					System.out.println("duplicate food item is not present ");
//				}
//			}
//		}
		
		ArrayList<String> aListFood=new ArrayList<String>();
		aListFood.add("A");
		aListFood.add("B");
		aListFood.add("B");
		
		LinkedHashMap<String, Integer> mapFood=new LinkedHashMap<String, Integer>();
		for(String food:aListFood)
		{
			if(!mapFood.containsKey(food))
			{
				mapFood.put(food, 1);
			}
			else 
			{
				//if we specify key it will return the value of specified key. i.e 1.
				int countValue=mapFood.get(food);
				countValue++;
				mapFood.put(food, countValue);
			}
		}
		System.out.println(mapFood);
	}
}
