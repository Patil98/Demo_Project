package Java_Logical_Practice;

public class Duplicates_Remove_From_String {

	public static void main(String[] args) {
		String s="bhushan";
		String result="";


		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			if(s.indexOf(ch)==s.lastIndexOf(ch))
			{
				result+=ch;
			}
		}

		System.out.println(result);


	}

}
