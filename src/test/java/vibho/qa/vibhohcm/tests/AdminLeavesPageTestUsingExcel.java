package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.utils.ExcelUtil;

public class AdminLeavesPageTestUsingExcel extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
	}


	@DataProvider
	public Object[][] getLeavesTestData(){
		Object employeeData[][]=ExcelUtil.getTestData("leaves");
		return employeeData;
	}
	@Test(priority=1, dataProvider = "getLeavesTestData")
	public void leavesAssigningFromExcelTest(String employeeNameAndCode, String leavesFromDate, String leavesToDate, String leaveType, String totalLeaves, String frequencyLeavesType, String frequencyOfLeaves){
		adminLeavesPage.clickLeavesTab();
		adminLeavesPage.clickAddLeaveButton();
		adminLeavesPage.selectEmployeeToAssignLeaves(employeeNameAndCode);
		adminLeavesPage.selectLeavesFromDate(leavesFromDate);
		adminLeavesPage.selectLeavesToDate(leavesToDate);
		adminLeavesPage.selectLeaveType(leaveType);
		adminLeavesPage.enterTotalLeaves(leaveType, totalLeaves);
		adminLeavesPage.selectFrequencyLeaves(leaveType, frequencyLeavesType);
		adminLeavesPage.enterNoOfFrequencyLeaves(leaveType, frequencyOfLeaves);
		adminLeavesPage.clickSaveButton();
		Assert.assertEquals(adminLeavesPage.getSuccessMessageAfterAddingLeaves(),"Leaves added successfully...");
		adminLeavesPage.clickOkButton();
		adminLeavesPage.clickExpandableSearchButton();
		adminLeavesPage.enterSearchKeyInSearchBar("S Hemanth (DEV14)");

	}

}
