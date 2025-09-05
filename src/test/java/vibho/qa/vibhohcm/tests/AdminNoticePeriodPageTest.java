package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminNoticePeriodPageTest extends BaseTest {
	
	private String noticePeriodNum=testUtil.generateRandomNumberTill(30);
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminResignationsPage = adminHomePage.clickOnResignationsTab();
		adminNoticePeriodPage=adminResignationsPage.clickOnNoticePeriodTab();
		
	}
	@Test
	public void updateTest() {
		adminNoticePeriodPage.clickOnActions();
		adminNoticePeriodPage.clickOnEdit();
		adminNoticePeriodPage.editNoticePeriod(noticePeriodNum);
		adminNoticePeriodPage.clickOnUpdate();
		Assert.assertTrue(adminNoticePeriodPage.clickOnOKButton());
	}

}
