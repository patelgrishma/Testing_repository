package TestngPkg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class FristCase {
  public WebDriver driver;
  @BeforeTest
  public void beforeTest() {
	  
	  ChromeOptions options = new ChromeOptions();
	  Map<String, Object> prefs = new HashMap<String, Object>();
	  prefs.put("credentials_enable_service", false);
	  prefs.put("profile.password_manager_enabled", false);
	  prefs.put("profile.password_manager_leak_detection", false);
	  options.setExperimentalOption("prefs", prefs);
	  driver = new ChromeDriver(options);
	  
//	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.saucedemo.com/");
	  
	 
  }
  
  @Test (priority=0)
  public void LoginPage() {
	  driver.findElement(By.id("user-name")).sendKeys("standard_user");
	  driver.findElement(By.id("password")).sendKeys("secret_sauce");
	  driver.findElement(By.id("login-button")).click(); 
  }
  
  @Test (priority=1)
  public void LoginPage2() {
	  String msg = driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div")).getText();
	  String expmsg = "Sauce Labs Backpack";
	  Assert.assertEquals(msg, expmsg);
	  
  }

  
  

  @AfterTest
  public void afterTest() {
  }

}
