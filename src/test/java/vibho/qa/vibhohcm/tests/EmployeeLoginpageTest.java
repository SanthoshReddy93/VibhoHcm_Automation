package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.pages.EmployeeHomePage;


public class EmployeeLoginpageTest extends BaseTest{
	@Epic("EPIC-100: design login for vibhohcm")
	@Story("US-Login: 101: design login page features for vibhohcm ")
	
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
			String actualURL= loginPage.getLoginPageTitle();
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
			String errorMessage=loginPage.gettingErrorMessageOfUsername(AppConstants.ADMIN_INVALID_USERNAME);
			Assert.assertEquals(errorMessage,AppConstants.ADMIN_PASSWORD_ERROR_MESSAGE);
		}


		@DataProvider
		public Object[][] adminInvalidCredentials() {
			return new Object[][] {
				{"Admin","123456"},
				{"dev","098765"},
				{"Admin","098765"},
				{"dev05","root"}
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
			employeeHomePage=(EmployeeHomePage) loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
			Object HomePage;
		
		}
		@Severity(SeverityLevel.BLOCKER)

		@Description("...testing user login with valid credentials...")
		@Test(priority=9)
		public void loginWithEmployeeValidCredentialsTest() {
			Object HomePage = loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
			
		}



	}


