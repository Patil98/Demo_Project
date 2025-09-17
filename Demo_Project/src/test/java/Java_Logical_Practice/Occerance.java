package Java_Logical_Practice;

import java.util.HashMap;
import java.util.Map;

public class Occerance {

	public static void main(String[] args) {
		String s="aabbdcaadefaad";
		
		Map<Character, Integer> oc=new HashMap();
		
		for(char ch:s.toCharArray())
		{
			oc.put(ch, oc.getOrDefault(ch, 0)+1);
		}
		
		for(Map.Entry<Character, Integer> c:oc.entrySet())
		{
			System.out.println(c.getKey()+" = "+c.getValue());
		}
	}

}
