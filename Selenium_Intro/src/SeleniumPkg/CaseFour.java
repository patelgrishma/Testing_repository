package SeleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaseFour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
		
		driver.findElement(By.linkText("REGISTER")).click();
		driver.findElement(By.name("firstName")).sendKeys("Grishma");
		driver.findElement(By.name("lastName")).sendKeys("Patel");
		driver.findElement(By.name("phone")).sendKeys("9876543211");
		driver.findElement(By.id("userName")).sendKeys("grishma@gmail.com");
		
		driver.findElement(By.name("address1")).sendKeys("Odhav");
		driver.findElement(By.name("city")).sendKeys("Ahmedabad");
		driver.findElement(By.name("state")).sendKeys("Gujarat");
		driver.findElement(By.name("postalCode")).sendKeys("380050");
		
		driver.findElement(By.id("email")).sendKeys("user1@test.com");
		driver.findElement(By.name("password")).sendKeys("user1");
		driver.findElement(By.name("confirmPassword")).sendKeys("user1");
		driver.findElement(By.name("submit")).click();
		
		driver.findElement(By.linkText("sign-in")).click();
		
		driver.findElement(By.name("userName")).sendKeys("user1@test.com");
		driver.findElement(By.name("password")).sendKeys("user1");
		driver.findElement(By.name("submit")).click();
		
		driver.findElement(By.linkText("SIGN-OFF")).click();
		
		

	}

}
