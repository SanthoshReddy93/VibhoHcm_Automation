package vibho.qa.vibhohcm.tests;

import org.testng.annotations.BeforeClass;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsPageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
	}
	

}
