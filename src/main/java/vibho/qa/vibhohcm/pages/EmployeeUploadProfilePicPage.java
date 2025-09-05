package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeUploadProfilePicPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By chooseFile =By.name("logo");
	private By submitButton = By.xpath("//button[text()='Submit']");
	
	
	
	//2. Create a page constructor
	public EmployeeUploadProfilePicPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	@Step("...choosing signature file of employee...")
	public void choosingSignatureFileOfEmployee(String fileName){
		
		eleUtil.waitForElementPresence(chooseFile, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/choosing file/"+fileName);
	}
	@Step("...clicking submit Button in upload profile pic...")
	public void clickSubmitButton() {
		eleUtil.waitForElementVisible(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.submitButton);
	}
	
	
	
}
