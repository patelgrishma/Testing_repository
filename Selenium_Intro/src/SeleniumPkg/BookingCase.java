package SeleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BookingCase {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.booking.com/");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\":rh:\"]")).sendKeys("Canada");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"autocomplete-result-0\"]/div/div/div/div[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"calendar-searchboxdatepicker\"]/div/div[1]/div/div[1]/table/tbody/tr[1]/td[5]/span")).click();
		driver.findElement(By.xpath("//*[@id=\"calendar-searchboxdatepicker\"]/div/div[1]/div/div[2]/table/tbody/tr[1]/td[7]/span")).click();
		//driver.findElement(By.xpath("//*[@id=\"indexsearch\"]/div[2]/div/div/form/div/div[2]/div/button")).click();
		
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("scrollBy(0, 200)");
		
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("#indexsearch > div.hero-banner-searchbox > div > form > div > div:nth-child(3) > div > button")).click();
		driver.findElement(By.xpath("//*[@id=\":ri:\"]/div/div[1]/div[2]/button[2]/span/span")).click();
		driver.findElement(By.xpath("//*[@id=\":ri:\"]/div/div[1]/div[2]/button[1]/span/span")).click();
		
		driver.findElement(By.xpath("//*[@id=\":ri:\"]/div/div[2]/div[2]/button[2]/span/span")).click();
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//*[@id=\":r6b:\"]")).click();
		Select age = new Select(driver.findElement(By.name("age")));
		//age.deselectAll();
		age.selectByVisibleText("5 years old");
	
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//*[@id=\":ri:\"]/div/div[4]/label")).click();
		
		//driver.findElement(By.xpath("//*[@id=\":ri:\"]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"indexsearch\"]/div[2]/div/form/div/div[4]/button")).click();
		
	}

}
