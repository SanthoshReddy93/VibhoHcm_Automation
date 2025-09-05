package vibho.qa.vibhohcm.tests;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.constants.AppConstants;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("EPIC-100: design login for vibhohcm")
@Story("US-Login: 101: design login page features for vibhohcm ")
public class LoginPageTest extends BaseTest {
	@Severity(SeverityLevel.TRIVIAL)
	@Description("...testing the title of the Login page...")
	@Test(priority=1)
	public void loginPageTitleTest() {
		String actualTitle= loginPage.getLoginPageTitle();
		Assert.assertEquals(actualTitle, AppConstants.LOGIN_PAGE_TITLE_VALUE);
	}
	
	@Severity(SeverityLevel.TRIVIAL)
	@Description("...testing the url of the login page...")
	@Test(priority=2)
	public void loginPageURLTest() {
		String actualURL= loginPage.getLoginPageURL();
		Assert.assertTrue(actualURL.contains(AppConstants.LOGIN_PAGE_URL_FRACTION_VALUE));
	}
	
	@Severity(SeverityLevel.NORMAL)
	@Description("...testing remember check box is available or not...")
	@Test(priority=3)
	public void rememberMeCheckBoxExist() {
		Assert.assertTrue(loginPage.isRememberMeCheckBoxExist());	
	}
	
	
	@Severity(SeverityLevel.CRITICAL)
	@Description("...testing the forget password link is available....")
	@Test(priority=4)
	public void forgotPwdLinkExistTest() {
		Assert.assertTrue(loginPage.isForgotPwdLinkExist());
	}
	
	
	@Severity(SeverityLevel.NORMAL)
	@Description("...testing username error message when entered only password and clicked sign in")
	@Test(priority=5)
	public void usernameErrorMessageTest() {
		loginPage.clearUsernameAndPasswordFields();
		String errorMessage=loginPage.gettingErrorMessageOfUsername(AppConstants.ADMIN_INVALID_PASSWORD);
		Assert.assertEquals(errorMessage,AppConstants.ADMIN_USERNAME_ERROR_MESSAGE);
	}
	
	
	@Severity(SeverityLevel.NORMAL)
	@Description("...testing password error message when entered only username and clicked sign in")
	@Test(priority=6)
	public void passwordErrorMessageTest() {
		loginPage.clearUsernameAndPasswordFields();
		String errorMessage=loginPage.gettingErrorMessageOfPassword(AppConstants.ADMIN_INVALID_USERNAME);
		Assert.assertEquals(errorMessage,AppConstants.ADMIN_PASSWORD_ERROR_MESSAGE);
	}
	
	
	@DataProvider
	public Object[][] adminInvalidCredentials() {
		return new Object[][] {
			{"Admin","123456"},
			{"dev","098765"},
			{"Admin","098765"}	
		};
	}
	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing user login with invalid credentials...")
	@Test(priority=7, dataProvider = "adminInvalidCredentials")
	public void loginAdminWithInValidCredentialsTest(String uname, String pwd) {
		String errorMessage=loginPage.gettingErrorMessageOfAdminWithInValidCredentials(uname, pwd);
		Assert.assertEquals(errorMessage,AppConstants.ADMIN_INVALID_CREDENTIALS_ERROR_MESSAGE);
	}
	
	
	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing admin user login with valid credentials...")
	@Test(priority=8)
	public void loginWithValidCredentialsTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		Assert.assertTrue(adminHomePage.isLogoutLinkExist());
	}
	@Severity(SeverityLevel.BLOCKER)
	@Description("...testing user login with valid credentials...")
	@Test(priority=9)
	public void loginWithEmployeeValidCredentialsTest() {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		Assert.assertTrue(adminHomePage.isLogoutLinkExist());
	}
	
	
	@Test(priority=9)
	public void loginWithEmployeeValidCredentialsForFirstTimeTest() {
		String employeeId="dev313";
		String passwordOld="root";
		String passwordNew="root";
		
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(employeeId, passwordOld);
		if(employeeHomePage.isChangePasswordPage()) {
			employeeHomePage.changingPasswordForFirstTime("root", "123456");
			Assert.assertTrue(employeeHomePage.passwordUpdatedSuccessPopUp());
			employeeHomePage.clickOkButton();
		}
		else {
			employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(employeeId, passwordNew); 
			
		}	
	}
}
	
