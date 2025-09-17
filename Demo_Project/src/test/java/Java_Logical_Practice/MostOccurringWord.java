package Java_Logical_Practice;

public class MostOccurringWord  {

	public static void main(String[] args) {
		 String arr[] = {"bhushan","patil","patil","portal"};
		 
		 int freq=0;
		 String most="";
		 
		 for(int i=0; i<arr.length; i++)
		 {
			 int count=1;
			 for(int j=i+1; j<arr.length; j++)
			 {
				 if(arr[i].equals(arr[j]))
				 {
					count++; 
				 }
			 }
			 
			 if(count>=freq)
			 {
				 most=arr[i];
				 freq=count;
				 
			 }
		 }
		 
		 System.out.println(freq);
		 System.out.println(most);
		
	}

}
