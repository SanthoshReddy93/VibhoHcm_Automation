package vibho.qa.vibhohcm.tests;

import org.testng.annotations.BeforeClass;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminPayrollPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	private String padyDate="31-Jan-2024";
	
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage= adminHomePage.clickOnPayRoll();
		
	}
	
}
