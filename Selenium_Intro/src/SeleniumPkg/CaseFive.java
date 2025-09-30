package SeleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaseFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.id("userName")).sendKeys("Grishma");
		driver.findElement(By.id("userEmail")).sendKeys("Grishma@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Dhanlaxmi Society, Odhav, Ahmedabad");
		driver.findElement(By.id("permanentAddress")).sendKeys("Dhanlaxmi Society, Odhav, Ahmedabad");
		driver.findElement(By.id("submit")).click();
		
		
		
	}

}
