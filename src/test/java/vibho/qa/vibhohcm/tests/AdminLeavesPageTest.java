package vibho.qa.vibhohcm.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.utils.ExcelUtil;

public class AdminLeavesPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
	}


	@Test(priority=1)
	public void leavesAssigning(){
		adminLeavesPage.clickLeavesTab();
		
		while(true) {
			adminLeavesPage.clickAddLeaveButton();
			adminLeavesPage.selectEmployeeToAssignLeavesByChoosingIndexRandomly();
			adminLeavesPage.selectLeavesFromDate(testUtil.generateRandomPreviousCalendarDate());
			adminLeavesPage.selectLeavesToDate(testUtil.generateRandomNextCalendarDate());
			adminLeavesPage.selectLeaveTypeByIndex(0);
			adminLeavesPage.selectLeaveTypeByIndex(1);
			List<String> selectedLeaveTypes=adminLeavesPage.gettingSelectedLeaveType();
			String firstLeaveType=selectedLeaveTypes.get(0);
			String secondLeaveType=selectedLeaveTypes.get(1);
			adminLeavesPage.enterTotalLeaves(firstLeaveType, "10");
			adminLeavesPage.selectFrequencyLeavesByIndex(firstLeaveType, 1);
			adminLeavesPage.enterNoOfFrequencyLeaves(firstLeaveType, "1");
			adminLeavesPage.enterTotalLeaves(secondLeaveType, "10");
			adminLeavesPage.selectFrequencyLeavesByIndex(secondLeaveType, 2);
			adminLeavesPage.enterNoOfFrequencyLeaves(secondLeaveType, "2");
			adminLeavesPage.clickSaveButton();

			if(adminLeavesPage.isSuccessMessageDisplayedAddingLeaves()) {
				Assert.assertTrue(adminLeavesPage.isSuccessMessageDisplayedAddingLeaves());
				adminLeavesPage.clickOkButton();
				break;
			}
			else {
				adminLeavesPage.clickOkButton();
			}
		}
//				adminLeavesPage.clickExpandableSearchButton();
		//		adminLeavesPage.enterSearchKeyInSearchBar("S Hemanth (DEV14)");

	}
	


}
