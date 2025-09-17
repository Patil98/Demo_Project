package Java_Logical_Practice;

import java.util.HashMap;
import java.util.Map;

public class MostOccuringCharInString {

	public static void main(String[] args) {
		String s="bhushan";
//		char[] ar=s.toCharArray();

		int freq=0;
		char cha=0;
		

		for(int i=0; i<s.length(); i++)
		{
			int count=1;
			char ch=s.charAt(i);
			for(int j=i+1; j<s.length(); j++)
			{
				char ch1=s.charAt(j);
				if(ch==ch1)
				{
					count++;
				}
			}
			if(freq<count)
			{
				freq=count;
				cha=ch;
				
			}
		}
		
	//-----------------------------------------------------	
		
//--> another way-->
		
//		
//		Map<Character, Integer> occ=new HashMap();
//
//		for(char ch:ar)
//		{
//			occ.put(ch, occ.getOrDefault(ch, 0)+1);
//
//			if(freq<occ.get(ch))
//			{
//				freq=occ.get(ch);
//				cha=ch;
//			}
//
//		}

		System.out.println("Most occurring char: " + cha);
		System.out.println("Frequency: " + freq);

	}

}
