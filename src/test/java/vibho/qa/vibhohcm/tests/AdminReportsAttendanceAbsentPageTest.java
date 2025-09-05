package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsAttendanceAbsentPageTest extends BaseTest {
	
	LocalDate date = LocalDate.now(); 
	private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	private String employeeName=null;
	private String AbsentDays=null;
	private String todayAttendance=null;
	boolean value=true;
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsAttendanceAbsentPage=adminReportsPage.clickOnAttendanceAbsentReportsTab();
	}
	
	@Test
	public void attendacneAbsentReportTest() throws InterruptedException {
		adminReportsAttendanceAbsentPage.selectEmployee();
		adminReportsAttendanceAbsentPage.selectStatusAll();
		adminReportsAttendanceAbsentPage.selectStartDate(TodayDate);
		adminReportsAttendanceAbsentPage.selectEndDate(TodayDate);
		adminReportsAttendanceAbsentPage.clickOnSubmit();
		AbsentDays=adminReportsAttendanceAbsentPage.getNoOfDaysAbsent();
		employeeName=adminReportsAttendanceAbsentPage.getEmployeeNameInTable();
		
		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
		adminAttendancePage.selectEmployeee(employeeName);
		adminAttendancePage.clickOnsubmit();
		todayAttendance=adminAttendancePage.getTodayAttendance();
		System.out.println("todayAttendance="+todayAttendance);
		if(todayAttendance.equals("P") & AbsentDays.equals("0")) value=true;
			
		else if((!(todayAttendance.equals("P")) & AbsentDays.equals("1"))) 	value=true;
		
		else value=false;
		
		Assert.assertTrue(value);
		
	}

}
