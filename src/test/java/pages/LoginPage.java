package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPage  {
	
	By companyCodeInput = By.xpath("//*[@id=\"companycode\"]");
	By usernameInput = By.xpath("//*[@id=\"signin-username\"]");
	By passwordInput = By.xpath("//*[@id=\"signin-password\"]");
	By signInButton = By.xpath("//*[@id=\"app\"]/div[1]/form/div/div/div/div/div[2]/div[4]/button");
	
	By dashboardHeader = By.xpath("//*[@id=\"nav-dashboards\"]");
	
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginPage(org.openqa.selenium.WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
	}
	
	public void login(String companyCode, String username, String password) {
		WebElement companyCodeField = wait.until(ExpectedConditions.visibilityOfElementLocated(companyCodeInput));
		companyCodeField.sendKeys(companyCode);
		WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
		usernameField.sendKeys(username);
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
		passwordField.sendKeys(password);
		WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
		signInBtn.click();	
	}
	
	public boolean dashboardPageIsDisplayed() {
		try {
			wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	
	

}
