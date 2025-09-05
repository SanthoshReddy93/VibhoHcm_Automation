package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeLoginPage {
	private WebDriver driver;
	private ElementUtil eleUtil; //for Utils add this line
	//private By locators
	private By username = By.id("username");
	private By password= By.id("password");
	private By signInButton=By.xpath("//button[@type='submit']");
	private By forgotPwdLink= By.linkText("Forgot password?");
	private By rememberMeCheckbox=By.xpath("//label[text()='Remember me']");
	private By invalidCredentialsErrorMessage=By.xpath("//div[@class='hcm-login-page']//div[contains(text(),'Your username or password is incorrect')]");
	private By usernameError=By.id("username-error");
	private By passwordError=By.id("password-error");
	


	public EmployeeLoginPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	//3. Create page actions/Methods
	@Step("...getting login page title...")
	public String getLoginPageTitle() {
		String title=eleUtil.waitForTitleContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.LOGIN_PAGE_TITLE_VALUE);
		System.out.println("Login Page Title: "+title);
		return title;
	}
	@Step("...getting login page url...")
	public String getLoginPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.LOGIN_PAGE_URL_FRACTION_VALUE);
		System.out.println("Login Page URL: "+url);
		return url;
	}
	@Step("...finding forgot pwd link is exist or not...")
	public boolean isForgotPwdLinkExist() {
		return eleUtil.waitForElementVisible(forgotPwdLink, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	@Step("...finding remember me checkbox is exist or not...")
	public boolean isRememberMeCheckBoxExist() {
		return eleUtil.waitForElementVisible(rememberMeCheckbox, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}

	@Step("...login with Employee username:{0} and  password: {1}...")
	public EmployeeHomePage doLoginAsEmployeeeWithValidCredentials(String un, String pwd) {
		eleUtil.waitForElementVisible(username, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(username, un);
		eleUtil.doSendKeys(password, pwd);
		eleUtil.doClick(signInButton);
		return new EmployeeHomePage(driver);
	}
	@Step("...login with inValid creadentials of Admin username:{0} and password: {1}...")
	public void doLoginAsAdminWithInValidCredentials(String un, String pwd) {
		eleUtil.waitForElementVisible(username, AppConstants.DEFAULT_LONG_TIME_OUT).sendKeys(un);
		eleUtil.doSendKeys(password, pwd);
		eleUtil.doClick(signInButton);	
	}
	@Step("...getting error text message of admin invalid creadentials username:{0} and  password: {1}...")
	public String gettingErrorMessageOfAdminWithInValidCredentials(String un, String pwd) {
		doLoginAsAdminWithInValidCredentials(un, pwd);
		return eleUtil.doElementGetText(invalidCredentialsErrorMessage);
	}
	@Step("...getting error message of username:{0} when entered only password and clicked sign in")
	public String gettingErrorMessageOfUsername(String pwd) {
		eleUtil.waitForElementVisible(password, AppConstants.DEFAULT_LONG_TIME_OUT).sendKeys(pwd);
		eleUtil.doClick(signInButton);
		return eleUtil.doElementGetText(usernameError);
	}
	@Step("...getting error message of password:{0} when entered only username and clicked sign in")
	public String gettingErrorMessageOfPassword(String pwd) {
		eleUtil.waitForElementVisible(username, AppConstants.DEFAULT_LONG_TIME_OUT).sendKeys(pwd);
		eleUtil.doClick(signInButton);
		return eleUtil.doElementGetText(passwordError);
	}
	@Step("...login with Employee username:{0} and  password: {1}...")
	public EmployeeHomePage doLoginAsEmployeeWithValidCredentials(String un, String pwd) {
		eleUtil.waitForElementVisible(username, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(username, un);
		eleUtil.doSendKeys(password, pwd);
		eleUtil.doClick(signInButton);
		return new EmployeeHomePage(driver);
	}
	@Step("...clearing username and password fields...")
	public void clearUsernameAndPasswordFields() {
		eleUtil.waitForElementVisible(username, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementVisible(password, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();

	}

	@Step("...clicking on forget password link in login page...")
	public EmployeeResetPasswordPage clickOnForgetPasswordLink() {
		eleUtil.waitForElementsPresence(forgotPwdLink, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(forgotPwdLink);
		return new EmployeeResetPasswordPage(driver);
	}

}


