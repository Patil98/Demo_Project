package Java_Logical_Practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class sortByValue {

	public static void main(String[] args) {
		Map<Character, String> unsorted=new HashMap();
		Map<Character, String> sorted=new LinkedHashMap();
		ArrayList<Character> list = new ArrayList();
	
		unsorted.put('a', "c");
		unsorted.put('e', "d");
		unsorted.put('b', "a");
		unsorted.put('d', "f");
		unsorted.put('c', "e");
		unsorted.put('f', "b");
		
		
		for(Map.Entry<Character, String> eachunsort:unsorted.entrySet())
		{
			list.add(eachunsort.getKey());
		}
		
		
		Collections.sort(list);
		
		
		for(Character li:list)
		{
			for (Map.Entry<Character, String> unsort:unsorted.entrySet()) {
				
				if(unsort.getKey().equals(li))
				{
					sorted.put(li,unsort.getValue());
				}
			}
		}
		
		System.out.println(sorted);
		
		
	}

}
