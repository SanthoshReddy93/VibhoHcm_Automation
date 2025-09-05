package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsLeaveClosingBalancePageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	private String selectDate=date.format(DateTimeFormatter.ofPattern("d"));
	int rows=0;
	String empName=null;
	String employeeName=null;
	String fromDate=null;
	String toDate=null;
	String days=null;
	String leaveClosingBalanceDays=null;
	boolean value=true;


	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsLeaveClosingBalancePage=adminReportsPage.clickOnLeaveClosingBalanceTab();
	}

	@Test
	public void leaveClosingBalanceReportTest() throws InterruptedException {
		adminReportsLeaveClosingBalancePage.clickOnEmpCotainer();
		adminReportsLeaveClosingBalancePage.selectOneEmployeeRandomly();
		adminReportsLeaveClosingBalancePage.selectStartDate(selectDate);
		adminReportsLeaveClosingBalancePage.selectEndDate(selectDate);
		adminReportsLeaveClosingBalancePage.clickOnSubmit();

		empName=adminReportsLeaveClosingBalancePage.getEmployeeName();
		fromDate=adminReportsLeaveClosingBalancePage.getFromDate();
		toDate=adminReportsLeaveClosingBalancePage.getToDate();
		days=adminReportsLeaveClosingBalancePage.getLeaveClosingBalanceDays();

		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminLeavesPage.clickExpandableSearchButton();
		adminLeavesPage.enterSearchKeyInSearchBar(empName);
		leaveClosingBalanceDays=adminLeavesPage.getLeaveClosingBalanceDaysInTimePeriod(fromDate, toDate);
		if(days.equalsIgnoreCase(leaveClosingBalanceDays)) value=true;
		else value=false;
		Assert.assertTrue(value);
	}

	
}