package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminWorkFromHomeHistoryPageTest extends BaseTest {
	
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
		adminWorkFromHomeHistoryPage=adminLeavesPage.clickOnWorkFromHomeHistoryButton();
	}


	@Test(priority=1)
	public void workFromHomeHistoryForApprove() throws InterruptedException{
		adminWorkFromHomeHistoryPage.selectStartDate(startDate);
		adminWorkFromHomeHistoryPage.selectEndDate(testUtil.generateRandomNextCalendarDate());
		adminWorkFromHomeHistoryPage.clickOnSearch();
		adminWorkFromHomeHistoryPage.getSingleEmployeDetails();
		adminWorkFromHomeHistoryPage.clickOnActions();
		adminWorkFromHomeHistoryPage.clickOnApprove();
		adminWorkFromHomeHistoryPage.clickOnYesForStatusChanged();
		adminWorkFromHomeHistoryPage.clickOnOkStatusChanged();
		adminWorkFromHomeHistoryPage.selectEmpName();
		adminWorkFromHomeHistoryPage.selectStartDateForEmp();
		adminWorkFromHomeHistoryPage.selectEndDateForEmp();
		adminWorkFromHomeHistoryPage.selectStatus(statusApproved);
		adminWorkFromHomeHistoryPage.clickOnSearch();
		Assert.assertTrue(adminWorkFromHomeHistoryPage.checkApprovedAdminStatus());
	}
	@Test(priority=2)
	public void workFromHomeHistoryForReject() throws InterruptedException{
		adminWorkFromHomeHistoryPage.selectAllName();
		adminWorkFromHomeHistoryPage.selectStartDate(startDate);
		adminWorkFromHomeHistoryPage.selectEndDate(testUtil.generateRandomNextCalendarDate());
		adminWorkFromHomeHistoryPage.selectStatus(statusInprogress);
		adminWorkFromHomeHistoryPage.clickOnSearch();
		adminWorkFromHomeHistoryPage.getSingleEmployeDetails();
		adminWorkFromHomeHistoryPage.clickOnActions();
		adminWorkFromHomeHistoryPage.clickOnReject();
		adminWorkFromHomeHistoryPage.clickOnYesForStatusChanged();
		adminWorkFromHomeHistoryPage.enterComments();
		adminWorkFromHomeHistoryPage.saveEnteredComments();
		adminWorkFromHomeHistoryPage.clickOnOkStatusChanged();
		adminWorkFromHomeHistoryPage.selectEmpName();
		adminWorkFromHomeHistoryPage.selectStartDateForEmp();
		adminWorkFromHomeHistoryPage.selectEndDateForEmp();
		adminWorkFromHomeHistoryPage.selectStatus(statusRejected);
		adminWorkFromHomeHistoryPage.clickOnSearch();
		Assert.assertTrue(adminWorkFromHomeHistoryPage.checkRejectedAdminStatus());
	}
}
