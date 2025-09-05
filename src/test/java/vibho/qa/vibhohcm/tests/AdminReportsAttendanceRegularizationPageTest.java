package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsAttendanceRegularizationPageTest extends BaseTest {
	
	LocalDate date = LocalDate.now(); 
	private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	private String startDate="1-Aug-2024";
	private String employeeName=null;
	private String empName=null;
	private String AbsentDays=null;
	private String dateAttendance=null;
	boolean value=true;
	
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsAttendanceRegularizationPage=adminReportsPage.clickOnAttendanceRegularizationReportsTab();
	}
	
	@Test
	public void attendanceRularizationTest() throws InterruptedException {
		adminReportsAttendanceRegularizationPage.selectEmployee();
		adminReportsAttendanceRegularizationPage.selectStatusAll();
		adminReportsAttendanceRegularizationPage.selectStartDate(startDate);
		adminReportsAttendanceRegularizationPage.selectEndDate(TodayDate);
		adminReportsAttendanceRegularizationPage.clickOnSubmit();
		adminReportsAttendanceRegularizationPage.getStatusInTable();
		employeeName=adminReportsAttendanceRegularizationPage.getEmployeeNameInTable();
		
		dateAttendance=adminReportsAttendanceRegularizationPage.getAttendanceDateInTable();
		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
		adminRegularizationPage=adminAttendancePage.clickOnRegularizationTab();
		adminRegularizationPage.clickOnSearch();
		adminRegularizationPage.sendEmployeeNameToSearch(employeeName);
		empName=adminRegularizationPage.getEmployeeName();
		if(employeeName.equals(empName)) value=true;
		else value=false;
		Assert.assertTrue(value);
	}
	
}
