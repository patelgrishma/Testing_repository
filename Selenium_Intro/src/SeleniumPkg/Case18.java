package SeleniumPkg;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Case18 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/");
		
		WebElement datebox = driver.findElement(By.name("bdaytime"));
		
		datebox.sendKeys("03041998");
		datebox.sendKeys(Keys.TAB);
		datebox.sendKeys("1201PM");
		
		driver.findElement(By.xpath("/html/body/form/input[2]")).click();
		
		Thread.sleep(5000);
		String msg = driver.findElement(By.xpath("/html/body/div[2]")).getText();
		System.out.println(msg);
		
		
	}

}
