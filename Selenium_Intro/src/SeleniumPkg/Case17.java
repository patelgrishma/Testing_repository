package SeleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Case17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/link.html");
		
		driver.findElement(By.xpath("/html/body/a[1]")).click();
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		driver.findElement(By.xpath("/html/body/a[2]")).click();
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		
		
		
		
		
	}

}
