package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminResignationsPageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				                                                     prop.getProperty("password").trim());
		adminResignationsPage = adminHomePage.clickOnResignationsTab();
	}
	
	@Test(priority = 1)
	public void exitInterViewTest() throws InterruptedException {
		//adminResignationsPage.selectMonth();
		adminResignationsPage.changePendingStatus();
		adminResignationsPage.selectEIStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		Assert.assertTrue(adminResignationsPage.clickOnOKButton());
		
	}
	@Test(priority = 2)
	public void pendingToEixtinterviewToPendingTest() {
		adminResignationsPage.clickOnExitInterviewTab();
		adminResignationsPage.selectPendingStatusFromEI();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		Assert.assertTrue(adminResignationsPage.clickOnOKButton());
	}
	@Test(priority = 3)
	public void approvedTest() throws InterruptedException {
		//adminResignationsPage.selectMonth();
		adminResignationsPage.changePendingStatus();
		adminResignationsPage.selectApprovedStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		adminResignationsPage.clickOnOKButton();
		Assert.assertTrue(adminResignationsPage.clickOnApprovedTabCheckData());
		
	}
	@Test(priority = 4)
	public void withDrawStatusTest() throws InterruptedException {
		adminResignationsPage.clickOnclearAll();
		//adminResignationsPage.selectMonth();
		adminResignationsPage.changePendingStatus();
		adminResignationsPage.selectEIStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		adminResignationsPage.clickOnOKButton(); 
		adminResignationsPage.clickOnExitInterviewTab();
		adminResignationsPage.selectWithdrawStatusFromExitInterview();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		adminResignationsPage.clickOnOKButton();
		Assert.assertTrue(adminResignationsPage.clickOnWithdrawTabCheckData());
		
	}
}
