package Selenium_Examples;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class getthepriceOftheAmazonProduct {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);

		//search the element
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("puma shoes");
		search.sendKeys(Keys.ENTER);


		//get the all the products
		List<WebElement> allproductprice = driver.findElements(By.xpath("//div[@role='listitem']//span[@class='a-price-whole']"));
		int count=0;
		for(WebElement price:allproductprice)
		{
			String productPrices = price.getText();
			System.out.println("Productprice: " + productPrices);
			count++;
		}

		Thread.sleep(2000);
		
		//get all product title
		List<WebElement> allproducttitles = driver.findElements(By.xpath("//a[@target='_blank']/h2/span"));
		for(WebElement title:allproducttitles)
		{
			String productTitle = title.getText();
			System.out.println("ProductTitle: " + productTitle);
		}

		//print the count of the all the product
		System.out.println(count);

		Thread.sleep(1000);

		driver.quit();
	}

}
