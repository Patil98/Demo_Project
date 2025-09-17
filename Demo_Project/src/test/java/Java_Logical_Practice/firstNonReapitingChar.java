package Java_Logical_Practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class firstNonReapitingChar {

	public static void main(String[] args) {

		String s="bhushanpatil";

		Map<Character, Integer> nrc = new LinkedHashMap();

		for(char ch:s.toCharArray())
		{
			nrc.put(ch, nrc.getOrDefault(ch, 0)+1);
		}

		int count=0;
		for(Map.Entry<Character, Integer> chr:nrc.entrySet())
		{
			if(chr.getValue()==1)
			{
				count++;
			}
			if(count==1)
			{
				System.out.print(chr.getKey());
				break;
			}

		}
		
		
		
		
		// 2nd approach
		
		/*int count=0;
		for(Character key:nrc.keySet()) {

			if(nrc.get(key)==1)
			{
				count++;
			}

			if(count==2)
			{
				System.out.println(key);
				break;
			}
		}*/

	}
}

