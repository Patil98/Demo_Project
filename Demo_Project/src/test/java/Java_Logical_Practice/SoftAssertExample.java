package Java_Logical_Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SoftAssertExample {

	
	@DataProvider(parallel=true)
	public Object loginData() {
	    return new Object[][]{
	    		{"username01","pass01"},  //0
	    		{"username02","pass02"},  //1
	    		{"username03","pass03"},  //2
	    		{"username04","pass04"},  //3
		
	    };
	}

}
