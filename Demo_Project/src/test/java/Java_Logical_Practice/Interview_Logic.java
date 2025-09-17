package Java_Logical_Practice;

import java.util.HashMap;
import java.util.Map;

public class Interview_Logic {

	public static void main(String[] args) {

		String s="bhushan maharashatra";
		char[] ch=s.toCharArray();

		int freq=0;
		char most=0;

		Map<Character, Integer> occ =new HashMap();

		for(char c:ch)
		{

			occ.put(c,occ.getOrDefault(c,0)+1);
			
			if(freq<occ.get(c))
			{
				freq=occ.get(c);
				most=c;	

			}

		}

		System.out.println(most);
		System.out.println(freq);

	}

}
