package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;

//import io.cucumber.java.After;
//import io.cucumber.java.Before;

public class BaseTestcucu {

	public static WebDriver driver;
	public static  WebDriverWait wait;
	 
	public void setup()
	{
		driver=new ChromeDriver();
		wait=new WebDriverWait(driver,java.time.Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		
	}
	 
	public void tearDown()
	{
		driver.quit();
	}
}
