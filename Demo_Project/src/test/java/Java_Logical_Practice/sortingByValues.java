package Java_Logical_Practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class sortingByValues {
	
	public static void main(String[] args) {
		
		Map<Character, String> unsorted=new HashMap();
		Map<Character, String> sorted=new LinkedHashMap();
		List<String> list = new ArrayList();
		
		unsorted.put('a', "f");
		unsorted.put('d', "c");
		unsorted.put('f', "a");
		unsorted.put('z', "e");
		unsorted.put('t', "b");
		unsorted.put('w', "d");
		
		
		for(Map.Entry<Character,String> un:unsorted.entrySet())
		{
			list.add(un.getValue());
		}
		
		
		Collections.sort(list);
		
		
		for(String li:list)
		{
			for(Map.Entry<Character,String> un:unsorted.entrySet())
			{
				if(un.getValue().equals(li))
				{
					sorted.put(un.getKey(), li);
				}
			}
		}
		
		
		System.out.println(sorted);
			
	}

}
