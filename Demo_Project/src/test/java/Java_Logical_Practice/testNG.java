package Java_Logical_Practice;

import org.testng.annotations.Test;

public class testNG {
	
	@Test(dataProvider="loginData",dataProviderClass=SoftAssertExample.class)
	public void login(String username, String pass) {
	    System.out.println(username+"--"+pass);
	}

}
