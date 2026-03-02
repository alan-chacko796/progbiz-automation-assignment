package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CrmEnquiry;
import pages.LoginPage;

public class CreateEnquiry extends BaseTest {
	
	//Verify that user can create a new enquiry successfully and the enquiry overview page displays correct information
	
	@Test(priority=2)
	public void createEnquiry() throws InterruptedException {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(prop.getProperty("companycode"),prop.getProperty("username"), prop.getProperty("password"));
		
		

		CrmEnquiry crmEnquiry = new CrmEnquiry(driver);
		crmEnquiry.navigateToCrmEnquiryAndFill
		(prop.getProperty("customername"), prop.getProperty("customermobile"), prop.getProperty("followupdate"), prop.getProperty("bussinessvalue"));
		
		Assert.assertTrue(driver.getPageSource().contains("Enquiry Overview"), "Enquiry creation failed");
		
		String overviewText = crmEnquiry.getBasicInfoText();
		
		Assert.assertTrue(overviewText.contains(prop.getProperty("username")), "Customer name not found in enquiry overview");
		

	}

}
