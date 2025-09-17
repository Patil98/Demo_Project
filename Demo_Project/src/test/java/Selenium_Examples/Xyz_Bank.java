package Selenium_Examples;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Xyz_Bank {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");

		Thread.sleep(5000);
		//click on the bank manager login
		driver.findElement(By.xpath("//button[text()='Bank Manager Login']")).click();

		//click on the open acc
		driver.findElement(By.xpath("//button[normalize-space(text())='Open Account']")).click();

		//select the customer name 
		WebElement custname = driver.findElement(By.id("userSelect"));

		Select cu = new Select(custname);
		cu.selectByVisibleText("Harry Potter");
		Thread.sleep(5000);
		
		//select the currency
		WebElement currency = driver.findElement(By.id("currency"));
		Select cur = new Select(currency);
		cur.selectByVisibleText("Rupee");
		Thread.sleep(5000);
		//click on the process button
		driver.findElement(By.xpath("//button[text()='Process']")).click();

		//handling the alert
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		
		Thread.sleep(5000);
		
		driver.quit();

	}

}
