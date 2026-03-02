package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CrmEnquiry {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;



    By crmEnquiryMenu = By.xpath("//a[@id='nav-crm']");
    By createEnquiryButton = By.id("nav-crm-create-enquiry");

    By customerNameInput = By.id("TxtCustomer");
    By customerMobileInput = By.id("customer-phone");
    By assignToDropdown = By.id("assignto");
    By followUpDateInput = By.id("next-followup-date");
    By followUpStatusDropdown = By.id("followup");
    By businessValueInput = By.id("business-value");
    By leadSourceDropdown = By.id("leadsource");
    By leadQualityDropdown = By.id("lead-quality");
    
    By businessTypeDropdownButton =By.xpath("//*[@id='app']/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[1]/div[2]/input");
    By businessTypeSelectAllCheckbox =By.xpath("(//input[contains(@class,'form-check-input')])[1]");
    By businessTypeDoneButton =By.xpath("//*[@id='app']/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[1]/div[2]/div/input");
    
    By categoryDropdownButton = By.xpath("(//select[contains(@class,'form-control')])[6]");

    By serviceTypeFreelamceRadio = By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[2]/input");
    By serviceTypeWorkfromhomeRadio= By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[3]/input");
    By serviceTypeOfficeRadio = By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[4]/input");
    
    By searchItemButton= By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[7]/div/div/table/tfoot/tr/td[1]/div/div[1]/div/div/i");
    
    By selectProduct= By.id("popup-item-row-0");
    By saveButton = By.id("btn-save-enquiry");
    By leadSourceSend = By.id("lead-source-name");
    By leadSourceSaveButton = By.id("btn-lead-source-save");
    By leadSourceCloseIcon = By.id("btn-lead-source-close-x");
    By enquiryOverviewHeader = By.xpath("//h1[text()='Enquiry Overview']");
    
    By basicInfoSection = By.xpath("//*[@id=\"basic-info\"]/div[1]/div/div[1]/p[5]");

    
    
    
    public CrmEnquiry(WebDriver driver)
    
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    public void navigateToCrmEnquiryAndFill(
            String customerName,
            String customerMobile,
            String followUpDateTime,
            String businessValue) throws InterruptedException 
    {
    	
    
    	
    	

    	WebElement emwnu = wait.until(ExpectedConditions.elementToBeClickable(crmEnquiryMenu));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", emwnu);
		try {
			emwnu.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", emwnu);
		}


    	WebElement createEm = wait.until(ExpectedConditions.elementToBeClickable(createEnquiryButton));
    	createEm.click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(customerNameInput))
                .sendKeys(customerName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(customerMobileInput))
                .sendKeys(customerMobile);

        
        Select assignToSelect =
                new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(assignToDropdown)));
        assignToSelect.selectByIndex(1);
        
        
        
        // Follow-up date
        WebElement followUpDateField =
                wait.until(ExpectedConditions.elementToBeClickable(followUpDateInput));

        followUpDateField.clear();

        System.out.println("Clearing follow-up date field and entering: " + followUpDateTime);

        js.executeScript(
            "arguments[0].value = arguments[1];" +
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
            followUpDateField,
            followUpDateTime
        );
        
        // Scroll pages
        js.executeScript("window.scrollBy(0,800)");

        Select followUpStatusSelect =
                new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(followUpStatusDropdown)));
        followUpStatusSelect.selectByIndex(1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(businessValueInput))
                .sendKeys(businessValue);
        
        Select leadQualityElement = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(leadQualityDropdown)));
        leadQualityElement.selectByIndex(2);

        Select leadSourceSelect =
                new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(leadSourceDropdown)));
        leadSourceSelect.selectByIndex(2);
        
        WebElement leadSourceInput = wait.until(ExpectedConditions.visibilityOfElementLocated(leadSourceSend));
        leadSourceInput.sendKeys("Website");
        
        WebElement leadSourceSaveBtn = wait.until(ExpectedConditions.elementToBeClickable(leadSourceSaveButton));
        leadSourceSaveBtn.click();
        
        WebElement leadSourceCloseBtn = wait.until(ExpectedConditions.elementToBeClickable(leadSourceCloseIcon));
        leadSourceCloseBtn.click();


        WebElement dropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(businessTypeDropdownButton));

        // Scroll element into center (avoids header overlap)
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                dropdown);

        // small offset scroll (HEADER FIX)
        js.executeScript("window.scrollBy(0,-120)");

        wait.until(ExpectedConditions.elementToBeClickable(dropdown));

        try {
            dropdown.click();
        } catch (Exception e) {
            // JS fallback click
            js.executeScript("arguments[0].click();", dropdown);
        }

        
        WebElement checkbox =
                wait.until(ExpectedConditions.elementToBeClickable(businessTypeSelectAllCheckbox));
        checkbox.click();

        // UI animation wait
        WebElement doneButton =
                wait.until(ExpectedConditions.elementToBeClickable(businessTypeDoneButton));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                doneButton);

        try {
            doneButton.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", doneButton);
        }
        
        
        

        
        WebElement serviceTypeRadio = wait.until(ExpectedConditions.elementToBeClickable(serviceTypeFreelamceRadio));
        serviceTypeRadio.click();
        
        WebElement serviceTypeRadio2 = wait.until(ExpectedConditions.elementToBeClickable(serviceTypeWorkfromhomeRadio));
        serviceTypeRadio2.click();
        
        WebElement serviceTypeRadio3 = wait.until(ExpectedConditions.elementToBeClickable(serviceTypeOfficeRadio));
        serviceTypeRadio3.click();
        
        WebElement searchItemBtn = wait.until(ExpectedConditions.elementToBeClickable(searchItemButton));
        searchItemBtn.click();
        
        WebElement selectProductBtn = wait.until(ExpectedConditions.elementToBeClickable(selectProduct));
        selectProductBtn.click();
        
        WebElement categoryDropdown = wait.until(ExpectedConditions.elementToBeClickable(categoryDropdownButton));
        Select categorySelect = new Select(categoryDropdown);
        categorySelect.selectByIndex(2);
        
        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
//        System.out.println("Scrolling to Save button and clicking it." + saveBtn);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", saveBtn);
		try {
			saveBtn.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", saveBtn);
		}
		
		WebElement enquiryHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(enquiryOverviewHeader));
		enquiryHeader.isDisplayed();
		
		
        

        
    }
    
    public  String getBasicInfoText() {
        WebElement basicInfo = wait.until(
            ExpectedConditions.visibilityOfElementLocated(basicInfoSection)
        );
        return basicInfo.getText();
        
        
        
        
    }
    
    
    
    
}