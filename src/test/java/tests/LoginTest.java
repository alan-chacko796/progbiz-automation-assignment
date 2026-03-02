package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	
	//Verify that user can login successfully with valid credentials
	@Test(priority = 1)
	public void ValidLoginTest() throws InterruptedException
	{
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(prop.getProperty("companycode"),prop.getProperty("username"), prop.getProperty("password"));
		
		Assert.assertTrue(loginPage.dashboardPageIsDisplayed(), "Dashboard page is NOT displayed after login");
	}

}
