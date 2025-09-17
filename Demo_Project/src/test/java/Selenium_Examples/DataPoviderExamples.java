package Selenium_Examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataPoviderExamples {

	@DataProvider(name="dataSet")
	public Iterator<Object> dataset()
	{
		List<Object> list = new ArrayList();
		list.add("bhushan");
		list.add("kuldeep");
		list.add("deepak");
		return list.iterator();
	}


	@Test(dataProvider="dataSet")
	public void dataReader(String names)
	{
		System.out.println("Name:"+names);
	}



}
