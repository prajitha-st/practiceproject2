package stepdefinition;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//import junit.framework.Assert;
import loginpage.Loginpagecucu;
import test.BaseTestcucu;
//import io.cucumber.java.en.Given;
public class Loginstepcucu extends BaseTestcucu
{
	Loginpagecucu login;
	@Given("Iam on the login page")
	public void openloginpage()
	{
		 login=new Loginpagecucu(driver,wait);
		 
		
	}
	@When("I enter invalid username and password and click the login button")
	public void invalidcredential(){
		login.enteruserpass("praji","123");
	}
	@Then("stay on the logic page")
	public void verifystayonlogin()
	{
		Assert.assertTrue(driver.getCurrentUrl().contains("account/login"),"user should remains logonpage after invalid login attempt");
	}
}
