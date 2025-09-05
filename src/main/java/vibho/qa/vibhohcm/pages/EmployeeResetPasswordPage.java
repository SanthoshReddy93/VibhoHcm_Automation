package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeResetPasswordPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By email=By.xpath("//input[@type='email']");
	private By resetButton=By.xpath("//button[text()='Reset']");
	private By successMessage=By.xpath("//div[contains(text(),'Password sent to your email id successfully...')]");
	private By errorMessage=By.xpath("//div[contains(text(),'Sorry you entered the incorrect email address')]");
	private By invalidFormatEmailErrorMessage=By.xpath("//li[text()='This value should be a valid email.']");
	private By signInHereLink=By.xpath("//span[text()='Sign In here']/parent::a");

	//2. Create a page constructor
	public EmployeeResetPasswordPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	@Step("...getting Reset Password page url...")
	public String getResetPasswordPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.EMPLOYEE_RESET_PASSWORD_PAGE_URL_FRACTION_VALUE);
		System.out.println("Reset Password Page URL: "+url);
		return url;
	}

	@Step("...entering employee email:{0} in the reset password page...")
	public void enterEmail(String email) {
		eleUtil.waitForElementPresence(this.email, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.email, email);
	}

	@Step("...clicking on the reset button in reset password page...")
	public void clickResetButton() {
		eleUtil.waitForElementPresence(this.resetButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.resetButton);
	}

	@Step("...finding success message is displaying or not after giving valid email to reset...")
	public boolean isSuccessMessageDisplaying() {
		return eleUtil.waitForElementVisible(this.successMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...finding error message is displaying or not after giving invalid email to reset...")
	public boolean isErrorMessageDisplaying() {
		return eleUtil.waitForElementVisible(this.errorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...finding error message is displaying or not after giving invalid format email to reset...")
	public boolean isErrorMessageDisplayingForInvalidFormatOfEmail() {
		return eleUtil.waitForElementVisible(this.invalidFormatEmailErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...finding Sign in here link is exist or not...")
	public boolean isSignInHereLinkExist() {
		return eleUtil.waitForElementVisible(this.signInHereLink, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...clicking on the sign in here link in reset password page...")
	public LoginPage clickSignInHereButton() {
		eleUtil.waitForElementPresence(this.signInHereLink, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.signInHereLink);
		return new LoginPage(driver);
	}


}
