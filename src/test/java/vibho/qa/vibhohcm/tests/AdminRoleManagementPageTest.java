package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminRoleManagementPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminRoleManagementPage= adminHomePage.clickOnRoleManagementTab();
	}
	String roleName="Automation "+testUtil.generateRandomText(5)+" role";
	
	@Test(priority=1)
	public void addRoleManagementTest() {
		adminRoleManagementPage.clickAddRoleButton();
		adminRoleManagementPage.enterRoleName(roleName);
		adminRoleManagementPage.clickSaveButton();
		Assert.assertTrue(adminRoleManagementPage.isSuccessMessageDisplayedAfterSaving());
		if(adminRoleManagementPage.isSuccessMessageDisplayedAfterSaving()) {
		adminRoleManagementPage.clickOkButton();
		}
		adminRoleManagementPage.clickAddRoleButton();
		adminRoleManagementPage.enterRoleName(roleName);
		adminRoleManagementPage.clickSaveButton();
		Assert.assertTrue(adminRoleManagementPage.isErrorMessageDisplyedAlreadyExistRole());
		if(adminRoleManagementPage.isErrorMessageDisplyedAlreadyExistRole()) {
		adminRoleManagementPage.clickOkButton();
		}
		adminRoleManagementPage.clickExpandableSearchButton();
		adminRoleManagementPage.enterSearchKeyInSearchBar(roleName);
		Assert.assertEquals(adminRoleManagementPage.getTextOfTheSeachedLeaveType(roleName), roleName);
		adminRoleManagementPage.clickEditButton(roleName);
		adminRoleManagementPage.enterRoleName("new "+roleName);
		adminRoleManagementPage.clickUpdateButton();
		Assert.assertTrue(adminRoleManagementPage.isSuccessMessageDisplyedAfterUpdating());
		if(adminRoleManagementPage.isSuccessMessageDisplyedAfterUpdating()) {
		adminRoleManagementPage.clickOkButton();
		}
		adminRoleManagementPage.clickExpandableSearchButton();
		adminRoleManagementPage.enterSearchKeyInSearchBar(roleName);
		Assert.assertEquals(adminRoleManagementPage.getTextOfTheSeachedLeaveType("new "+roleName), "new "+roleName);
	}

}
