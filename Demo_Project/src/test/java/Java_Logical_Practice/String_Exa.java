package Java_Logical_Practice;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class String_Exa {

	public static void main(String[] args) {
		String s="bhushan";
		char[] ch = s.toCharArray();
		Set<Character> s1=new LinkedHashSet<Character>();
		
		for(char c:ch)
		{
			s1.add(c);
		}
		
		System.out.println(s1);
		
	}

}
