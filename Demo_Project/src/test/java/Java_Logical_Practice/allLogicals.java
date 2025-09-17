package Java_Logical_Practice;

public class allLogicals {

	public static void main(String[] args) {

		String s="bhushan patil civil Engineer";
		int count=0;
		
		for(int i=0; i<s.length(); i++)
		{
			char ch =s.charAt(i);
			if(ch!=' ') {
				count++;
			}
		}
		
		System.out.println(count);
	}
}
