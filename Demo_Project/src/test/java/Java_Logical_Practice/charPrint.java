package Java_Logical_Practice;

public class charPrint {

	public static void main(String[] args) {
		String s="a2b3c4d5";
		
		for(int i=0; i<s.length(); i+=2)
		{
			char ch=s.charAt(i);
			char ch1=s.charAt(i+1);       
			int a=(int)(ch1-48);
			
			for(int j=1; j<=a; j++)
			{
				System.out.print(ch);
			}	
		}	
	}

}
