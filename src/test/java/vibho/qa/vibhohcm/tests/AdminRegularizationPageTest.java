package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminRegularizationPageTest extends BaseTest {

	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
		adminRegularizationPage=adminAttendancePage.clickOnRegularizationTab();

	}

	@Test(priority = 1) 
	public void isTableDataDispayingTest() {
		Assert.assertTrue(adminRegularizationPage.isTableDataDispaying());
	}
	
	@Test(priority = 2)
	public void afterRegularizationApprovedTest() {
		Assert.assertTrue(adminRegularizationPage.afterRegularizationApproved());
	}
	@Test(priority = 3)
	public void afterRegularizationRejectedTest() {
		Assert.assertTrue(adminRegularizationPage.afterRegularizationRejected());
	}

}
