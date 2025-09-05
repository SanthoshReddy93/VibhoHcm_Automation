package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.constants.AppConstants;

public class EmployeeResetPasswordPageTest  extends BaseTest{
	@BeforeClass
	public void runThisTest() {
		employeeResetPasswordPage=loginPage.clickOnForgetPasswordLink();
	}



	@Severity(SeverityLevel.TRIVIAL)
	@Description("...testing the url of the Reset password page...")
	@Test(priority=1)
	public void resetPasswordPageURLTest() {
		String actualURL= employeeResetPasswordPage.getResetPasswordPageURL();
		Assert.assertTrue(actualURL.contains(AppConstants.EMPLOYEE_RESET_PASSWORD_PAGE_URL_FRACTION_VALUE));
	}



	@Severity(SeverityLevel.NORMAL)
	@Description("...testing sign in here link is available or not...")
	@Test(priority=2)
	public void signInHereLinkExist() {
		Assert.assertTrue(employeeResetPasswordPage.isSignInHereLinkExist());	
	}


	@Severity(SeverityLevel.TRIVIAL)
	@Description("...testing invalid format email  error message ...")
	@Test(priority=3)
	public void invalidFormatEmailErrorMessageTest() {
		employeeResetPasswordPage.enterEmail("Automation Automantion");
		employeeResetPasswordPage.clickResetButton();
		Assert.assertTrue(employeeResetPasswordPage.isErrorMessageDisplayingForInvalidFormatOfEmail());
	}


	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing error message with invalid email")
	@Test(priority=4)
	public void invalidEmailErrorMessageTest() {
		employeeResetPasswordPage.enterEmail("Automationemailinvalid@gmail.com");
		employeeResetPasswordPage.clickResetButton();
		Assert.assertTrue(employeeResetPasswordPage.isErrorMessageDisplaying());
	}

	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing success message with valid email")
	@Test(priority=5)
	public void validEmailSuceessMessageTest() {
		employeeResetPasswordPage.enterEmail(AppConstants.EMPLOYEE_VALID_COMPANY_EMAIL);
		employeeResetPasswordPage.clickResetButton();
		Assert.assertTrue(employeeResetPasswordPage.isSuccessMessageDisplaying());
	}
	
	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing sign in here link working or not")
	@Test(priority=6)
	public void signInHereLinkTest() {
		employeeResetPasswordPage.clickSignInHereButton();
		Assert.assertEquals(loginPage.getLoginPageURL(), "https://in.dev.vibhohcm.com/master"); 
	}



}
