package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminLeaveTypesPageTest extends BaseTest {

	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminLeaveTypesPage= adminConfigurationMenuPage.clickOnLeaveTypes();
	}
	String leaveTypeName="Automation "+testUtil.generateRandomText(5)+" Leave Type";


	@Test(priority=1)
	public void addLeaveTypeTest() {
		adminLeaveTypesPage.clickAddLeaveTypeButton();
		adminLeaveTypesPage.enterLeaveTypeName(leaveTypeName);
		adminLeaveTypesPage.clickSaveButton();
		Assert.assertTrue(adminLeaveTypesPage.isSuccessMessageDisplayedSavingLeaveType());
		if(adminLeaveTypesPage.isSuccessMessageDisplayedSavingLeaveType()) {
		adminLeaveTypesPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameLeaveTypeTest() {
		adminLeaveTypesPage.clickAddLeaveTypeButton();
		adminLeaveTypesPage.enterLeaveTypeName(leaveTypeName);
		adminLeaveTypesPage.clickSaveButton();
		Assert.assertTrue(adminLeaveTypesPage.isErrorMessageDisplayedSavingLeaveType());
		if(adminLeaveTypesPage.isErrorMessageDisplayedSavingLeaveType()) {
		adminLeaveTypesPage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedLeaveTypeTest() {
		adminLeaveTypesPage.clickExpandableSearchButton();
		adminLeaveTypesPage.enterSearchKeyInSearchBar(leaveTypeName);
		Assert.assertEquals(adminLeaveTypesPage.getTextOfTheSeachedLeaveType(leaveTypeName), leaveTypeName);
	}
	@Test(priority=4)
	public void updatingTheSearchedLeaveTypeTest() {
		adminLeaveTypesPage.clickEditButton(leaveTypeName);
		adminLeaveTypesPage.enterLeaveTypeName("new "+leaveTypeName);
		adminLeaveTypesPage.clickUpdateButton();
		Assert.assertTrue(adminLeaveTypesPage.isSuccessMessageDisplayedUpdatingLeaveType());
		if(adminLeaveTypesPage.isSuccessMessageDisplayedUpdatingLeaveType()) {
		adminLeaveTypesPage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingUpdatedLeaveTypeTest() {
		adminLeaveTypesPage.clickExpandableSearchButton();
		adminLeaveTypesPage.enterSearchKeyInSearchBar(leaveTypeName);
		Assert.assertEquals(adminLeaveTypesPage.getTextOfTheSeachedLeaveType("new "+leaveTypeName), "new "+leaveTypeName);


	}

}
