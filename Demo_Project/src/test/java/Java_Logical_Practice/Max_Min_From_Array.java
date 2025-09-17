package Java_Logical_Practice;

public class Max_Min_From_Array {
	
	public static void main(String[] args) {
		int ar[]= {1,3,5,4,6,2};
		
		int max=2;
		int min=2;
		int n=ar.length;
		
		for(int i=0; i<ar.length; i++)
		{
			for(int j=i+1; j<ar.length; j++)
			{
				if(ar[i]>ar[j])
				{
					int temp=ar[i];
					ar[i]=ar[j];
					ar[j]=temp;
				}
			}
		}
		
		System.out.println("2nd max:"+ar[n-max]);
		System.out.println("2nd min:"+ar[min-1]);
		
		
	}

}
