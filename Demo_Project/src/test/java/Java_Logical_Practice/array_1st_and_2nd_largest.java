package Java_Logical_Practice;

public class array_1st_and_2nd_largest {

	public static void main(String[] args) {
		int ar[]= {1,5,6,8,9,7};
		int secondlargets=2;
		int thirdsmallest=3;
		
		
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
//			System.out.println(ar[i]);
			
		}
		
		System.out.println(ar[ar.length-secondlargets]);
		System.out.println(ar[thirdsmallest-1]);
		
		

	}

}
