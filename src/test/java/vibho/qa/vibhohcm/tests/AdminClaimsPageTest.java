package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminClaimsPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminClaimsPage = adminHomePage.clickOnClaimsTab();
	}
	
	@Test(priority = 1)
	public void doActionApprovedTest() throws Exception {
		//adminClaimsPage.selectMonth();
		//adminClaimsPage.clickOnSubmitButton();
		//adminClaimsPage.mouseActionToApprove();
		adminClaimsPage.clickOnApprove();
		adminClaimsPage.ClickOnYesButton();
		adminClaimsPage.enterApprovedComments();
		adminClaimsPage.clickOnSaveAfterApprovedOrRejected();
		Assert.assertTrue(adminClaimsPage.clickOnOkSaveAfterApprovedOrRejected());
	}
	
	@Test(priority = 2)
	public void CheckDataPresenceAfterApprovedAndClickOnPay() throws Exception {
		adminClaimsPage.gotoApprovedTab();
		adminClaimsPage.ClickOnYesButton();
		Assert.assertTrue(adminClaimsPage.gotoPayTab());
	}
	@Test(priority = 3)
	public void doActionRejectTest() throws Exception {
		adminClaimsPage.ClickOnclearAll();
		//adminClaimsPage.selectMonth();
		//adminClaimsPage.clickOnSubmitButton();
		//adminClaimsPage.mouseActionToApprove();
		adminClaimsPage.clickOnReject();
		adminClaimsPage.ClickOnYesButton();
		adminClaimsPage.enterRejectedComments();
		adminClaimsPage.clickOnSaveAfterApprovedOrRejected();
		Assert.assertTrue(adminClaimsPage.clickOnOkSaveAfterApprovedOrRejected());
	}
	@Test(priority = 4)
	public void checkDataInRejectedTab() throws Exception {
		Assert.assertTrue(adminClaimsPage.gotoRejectTab());
	}
}
