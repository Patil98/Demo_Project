package Java_Logical_Practice;

public class occurenceString {
	
	public static void main(String[] args) {
		String s="aabbbcccc";
		int[] ar=new int[256];
		
		for(int i=0; i<s.length(); i++)
		{
			char ch=s.charAt(i);
			int n=(int)ch;
			ar[n]++;
			
		}
		for(int i=0; i<256; i++)
		{
			if(ar[i]!=0)
			{
				System.out.println((char)i +":"+ar[i]);
			}
		}
		
	}

}
