package vibho.qa.vibhohcm.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.testutils.TestUtil;

public class AdminNotificationsPageTest extends BaseTest{
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminNotificationsPage=adminHomePage.clickOnNotificationsTab();
	}
	
	String notificationsTitle="Auto "+testUtil.generateRandomText(5)+" Title";
	
	@Test(priority=1)
	public void sendingNotificationToOneEmployeeTest(){
		adminNotificationsPage.clickAddNotificationsButton();
		adminNotificationsPage.enterNotificationsTitle(notificationsTitle);
		adminNotificationsPage.selectIsAllEmployees("no");
		adminNotificationsPage.selectEmployeeRandomlyByIndexAndGetText();
		adminNotificationsPage.enterNotificationsMessage(TestUtil.generateRandomText(100));
		adminNotificationsPage.clickSaveButton();
		if(adminNotificationsPage.isSuccessMessageDisplayedAfterSaving()) {
			adminNotificationsPage.clickOkButton();
		}
	}           
	
	@Test(priority=2)
	public void sendingNotificationToAllEmployeeTest() {
		adminNotificationsPage.clickAddNotificationsButton();
		adminNotificationsPage.enterNotificationsTitle(notificationsTitle);
		adminNotificationsPage.selectIsAllEmployees("yes");
		adminNotificationsPage.enterNotificationsMessage(TestUtil.generateRandomText(100));
		adminNotificationsPage.clickSaveButton();
		if(adminNotificationsPage.isSuccessMessageDisplayedAfterSaving()) {
			adminNotificationsPage.clickOkButton();
		}
		
	}

}
