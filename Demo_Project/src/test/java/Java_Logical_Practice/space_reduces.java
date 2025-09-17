package Java_Logical_Practice;

public class space_reduces {

	public static void main(String[] args) {

		String s = "bhushan   QA    automation";
		String s1 = "";
		
		boolean lastWasSpace = false;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				s1 += ch;
				lastWasSpace = false;
			} else {
				if (!lastWasSpace) {
					s1 +=' ';
					lastWasSpace = true;
				}
			}
		}
		System.out.println(s1);
	}	
}