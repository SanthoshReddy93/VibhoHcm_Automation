package vibho.qa.vibhohcm.tests;

import org.openqa.selenium.ElementClickInterceptedException;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.pages.EmployeeNotificationsPage;
import vibho.qa.vibhohcm.testutils.TestUtil;

public class EmployeeNotificationsPageTest extends BaseTest {
	String notificationsTitle="Auto "+testUtil.generateRandomText(5)+" Title";

	@Test
	public void employeeNotificationsPageTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminNotificationsPage=adminHomePage.clickOnNotificationsTab();
		adminNotificationsPage.clickAddNotificationsButton();
		adminNotificationsPage.enterNotificationsTitle(notificationsTitle);
		adminNotificationsPage.selectIsAllEmployees("All");
		//adminNotificationsPage.selectEmployeeByIndex(2);
		adminNotificationsPage.enterNotificationsMessage(TestUtil.generateRandomText(10));
		adminNotificationsPage.clickSaveButton();
		if(adminNotificationsPage.isSuccessMessageDisplayedAfterSaving()) {
			adminNotificationsPage.clickOkButton();
		}
		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeNotificationsPage=employeeHomePage.clickOnNotificationsTab();
		employeeNotificationsPage.clickExpandableSearchButton();
		employeeNotificationsPage.enterSearchKeyInSearchBar(notificationsTitle);
		Thread.sleep(2000);
		Assert.assertTrue(employeeNotificationsPage.checkNotificationTitleDisplayedOrNot(notificationsTitle));

	}
}













