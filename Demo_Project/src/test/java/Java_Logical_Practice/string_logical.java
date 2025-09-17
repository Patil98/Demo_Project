package Java_Logical_Practice;

public class string_logical {

	public static void main(String[] args) {
		String s="bhushan patil";
		String [] ar=s.split(" ");
		
		for(int i=0; i<ar.length; i++)
		{
			for(int j=ar[i].length()-1; j>=0; j--)
			{
				System.out.print(ar[i].charAt(j));
			}
			System.out.print(" ");
		}

	}

}
