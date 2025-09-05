package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminLeavesHistoryPageTest extends BaseTest {
	
	private String startDate="1-Jan-2024";//TestUtil.generateRandomNextCalendarDate();//"1-Jan-2024";
	LocalDate date = LocalDate.now(); 
	private String endDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));//"31-Jul-2024";
	private String statusApproved="Approved";
	private String statusRejected="Rejected";
	private String statusInprogress="Inprogress";
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminLeavesHistoryPage=adminLeavesPage.clickOnLeavesHistoryButton();
	}
	@Test
	public void leavesHistoryForApproved() throws InterruptedException {
		adminLeavesHistoryPage.selectStartDate(startDate);
		adminLeavesHistoryPage.selectEndDate(testUtil.generateRandomNextCalendarDate());
		adminLeavesHistoryPage.clickOnSearch();
		adminLeavesHistoryPage.getSingleEmployeDetails();
		adminLeavesHistoryPage.clickOnActions();
		adminLeavesHistoryPage.clickOnApprove();
		adminLeavesHistoryPage.clickOnYesForStatusChanged();
		adminLeavesHistoryPage.clickOnOkStatusChanged();
		adminLeavesHistoryPage.selectEmpName();
		adminLeavesHistoryPage.selectStartDateForEmp();
		adminLeavesHistoryPage.selectEndDateForEmp();
		adminLeavesHistoryPage.selectStatus(statusApproved);
		adminLeavesHistoryPage.clickOnSearch();
		Assert.assertTrue(adminLeavesHistoryPage.checkApprovedAdminStatus());
	}
	@Test(priority=2)
	public void leavesHistoryForReject() throws InterruptedException{
		adminLeavesHistoryPage.selectAllName();
		adminLeavesHistoryPage.selectStartDate(startDate);
		adminLeavesHistoryPage.selectEndDate(testUtil.generateRandomNextCalendarDate());
		adminLeavesHistoryPage.selectStatus(statusInprogress);
		adminLeavesHistoryPage.clickOnSearch();
		adminLeavesHistoryPage.getSingleEmployeDetails();
		adminLeavesHistoryPage.clickOnActions();
		adminLeavesHistoryPage.clickOnReject();
		adminLeavesHistoryPage.clickOnYesForStatusChanged();
		adminLeavesHistoryPage.enterComments();
		adminLeavesHistoryPage.saveEnteredComments();
		adminLeavesHistoryPage.clickOnOkStatusChanged();
		adminLeavesHistoryPage.selectEmpName();
		adminLeavesHistoryPage.selectStartDateForEmp();
		adminLeavesHistoryPage.selectEndDateForEmp();
		adminLeavesHistoryPage.selectStatus(statusRejected);
		adminLeavesHistoryPage.clickOnSearch();
		Assert.assertTrue(adminLeavesHistoryPage.checkRejectedAdminStatus());
	}


}
