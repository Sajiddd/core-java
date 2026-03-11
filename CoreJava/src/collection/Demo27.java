package collection;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Demo27 
{
	public static void main(String[] args) 
	{
		//finding duplicate items and counting their occurrence.
		ArrayList<String> allFood=new ArrayList<String>();
		allFood.add("Panipuri");
		allFood.add("Masalapuri");
		allFood.add("Masalapuri");
		allFood.add("Shevpuri");
		allFood.add("Chunmuri");
		allFood.add("Chunmuri");
		System.out.println("all food items of ArrayList ");
		System.out.println(allFood);
		System.out.println("===============================");
		
		//Adding all these items to LinkedHashMap class
		LinkedHashMap<String, Integer> mapFood=new LinkedHashMap<String, Integer>();
		
		System.out.println("LinkedHashMap values ");
		for(String key:allFood)
		{
			if(!mapFood.containsKey(key))//if the values are not present in LinkedHashMap then add those values.
			{
				//adding food item as key and 1 count as its value.
				mapFood.put(key, 1);
			}
			else//if the values are already present in LinkedHashMap then print those values and their count. 
			{
				//getting duplicate key and its value which initially will be 1.
				int valueCount=mapFood.get(key);
				valueCount++; //increasing key value by 1.
				//updating value to the LinkedHashMap
				mapFood.put(key, valueCount);
			}
		}
		System.out.println(mapFood);//printing the LinkedHashMap items.
	}
}
