package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminTaskManagementPageTest extends BaseTest {
	
	String taskName= "task"+testUtil.generateRandomText(5);
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminTimesheetPage = adminHomePage.clickOnTimeSheetTab();
		adminTaskManagementPage = adminTimesheetPage.clickOnTaskManagementTab();
			
	}
	
	@Test(priority = 1)
	public void addTaskNameTest() {
		adminTaskManagementPage.clickOnAddTask();
		adminTaskManagementPage.enterTaskName(taskName);
		adminTaskManagementPage.clickOnSaveTask();
		Assert.assertTrue(adminTaskManagementPage.clickOnOKButton());
	}
	@Test(priority = 2)
	public void searchTaskNameTest() {
		Assert.assertTrue(adminTaskManagementPage.searchTaskName(taskName));
	}
	@Test(priority = 3)
	public void updteTaskNameTest() {
		adminTaskManagementPage.editTaskName();
		adminTaskManagementPage.enterNewTaskName("new"+taskName);
		adminTaskManagementPage.clickOnUpdate();
		Assert.assertTrue(adminTaskManagementPage.clickOnOKButton());
	}

}
