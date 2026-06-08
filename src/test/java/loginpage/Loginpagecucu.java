package loginpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpagecucu {

	WebDriver driver;
	WebDriverWait wait;
	public Loginpagecucu(WebDriver driver,WebDriverWait wait)
	{
		this.driver=driver;
		this.wait=wait;
	}
	//locator
	By username=By.xpath("//input[@id='_R_1h6kqsqppb6amH1_']");
	By password1=By.xpath("//input[@id='_R_1h6kqsqppb6amH1_']");
	By button1=By.xpath("//div[@class='x1ja2u2z x78zum5 x2lah0s x1n2onr6 xl56j7k x6s0dn4 xozqiw3 x1q0g3np x972fbf x10w94by x1qhh985 x14e42zd x9f619 xtvsq51 xqbgfmv xbe3n85 x7a1id4 x1d9i5bo x1xila8y x1bumbmr xc8cyl1']//div[@class='html-div xdj266r xat24cr xexx8yu xyri2b x18d9i69 x1c1uobl x6s0dn4 x78zum5 xl56j7k x1e0frkt xf0ucvx xx2axb6']");

public void enteruserpass(String user,String pass)
{
	WebElement userfield=wait.until(ExpectedConditions.visibilityOfElementLocated(username));
	userfield.sendKeys(user);
	WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(password1));
	password.sendKeys(pass);
	WebElement signbutton=wait.until(ExpectedConditions.elementToBeClickable(button1));
	signbutton.click();
	
	
}
}

