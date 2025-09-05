package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReasnosPageTest extends BaseTest {
	
	private String reasonName= "reason"+testUtil.generateRandomText(5);
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminResignationsPage = adminHomePage.clickOnResignationsTab();
		adminReasnosPage=adminResignationsPage.clickOnReasonsTab();
	
	}
	
	@Test(priority = 1)
	public void addReasonsTest() {
		adminReasnosPage.clickOnAddReasons();
		adminReasnosPage.enterReason(reasonName);
		adminReasnosPage.clickOnSave();
		Assert.assertTrue(adminReasnosPage.clickOnOKButton());
	}

	@Test(priority = 2)
	public void addSameReasonsTest() {
		adminReasnosPage.clickOnAddReasons();
		adminReasnosPage.enterReason(reasonName);
		adminReasnosPage.clickOnSave();
		Assert.assertTrue(adminReasnosPage.clickOnOKButton());
	}

}
