package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeUploadSignaturePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By updateSignature =By.xpath("//a[@class='hcm-btn hcm-btn-primary waves-effect waves-light']");
	private By enterText =By.id("modal_tex_signature_name");
	private By submitSignature = By.xpath("(//button[text()=' Submit Signature'])[1]");
	


	//2. Create a page constructor
	public EmployeeUploadSignaturePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...clicking update signature Button in upload signature...")
	public void clickUpdateSignature() {
		eleUtil.waitForElementVisible(this.updateSignature, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateSignature);
	}
	@Step("... entering signature text...")
	public void enterSinatureText(String signatureText) {
		eleUtil.waitForElementPresence(this.enterText, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doSendKeys(this.enterText, signatureText);
	}
	@Step("...clicking submit Button in upload profile pic...")
	public void clickSubmitSignatureButton() {
		eleUtil.waitForElementVisible(this.submitSignature, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.submitSignature);
	}
	
	
	
	
	
}


