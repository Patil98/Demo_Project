package Java_Logical_Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class removeDuplicatesFromArrayList {

	public static void main(String[] args) {
		
		
		List<Integer> oldlist = Arrays.asList(1,2,2,3,5,6,6,7,9,7);
		ArrayList<Integer> newlist = new ArrayList();
		
		
		for(int old:oldlist)
		{
			if(!newlist.contains(old))
			{
				newlist.add(old);
			}
		}
		
		System.out.println(newlist);	
	}


}
