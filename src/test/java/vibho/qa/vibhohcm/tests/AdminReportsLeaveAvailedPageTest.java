package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsLeaveAvailedPageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	private String selectDate=date.format(DateTimeFormatter.ofPattern("d"));
	int rows=0;
	String empName=null;
	String employeeName=null;
	String leaveDays=null;
	String leaveApprovedDays=null;
	boolean value=true;
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminleaveAvailedPage=adminReportsPage.clickOnLeaveAvailedTab();
	}

	@Test
	public void leaveAvailedReportTest() throws InterruptedException {
		adminleaveAvailedPage.clickOnEmpCotainer();
		adminleaveAvailedPage.selectAllEmp();
		adminleaveAvailedPage.clickOnViewContainer();
		adminleaveAvailedPage.selectDeatiledView();
		adminleaveAvailedPage.selectStartDate(selectDate);
		adminleaveAvailedPage.selectEndDate(selectDate);
		adminleaveAvailedPage.clickOnSubmit();
		rows=adminleaveAvailedPage.getTableRows();
		System.out.println("no.of.rows="+rows);
		if(rows>=1) {
			empName=adminleaveAvailedPage.getEmployeeName();
			leaveDays=adminleaveAvailedPage.getLeaveAvailedDays();
			adminLeavesPage=adminHomePage.clickOnLeavesTab();
			adminLeavesHistoryPage=adminLeavesPage.clickOnLeavesHistoryButton();
			adminLeavesHistoryPage.selectEemployee(empName);
			adminLeavesHistoryPage.clickOnSearch();
			employeeName=adminLeavesHistoryPage.getEmployeName();
			leaveApprovedDays=adminLeavesHistoryPage.getEmployeLeaveApprovedDays();
			System.out.println("empname="+empName);
			System.out.println("employeeName="+employeeName);
			System.out.println("emp leave availed days="+leaveDays);
			System.out.println("employee approved days="+leaveApprovedDays);
			if((empName.equals(employeeName)) & (leaveDays.equalsIgnoreCase(leaveApprovedDays))) {
				value=true;
			}
			else {
				value=false;
			}
			
			
		}
		Assert.assertTrue(value);
	}
}
