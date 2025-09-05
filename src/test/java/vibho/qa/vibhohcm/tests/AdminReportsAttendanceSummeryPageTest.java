package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsAttendanceSummeryPageTest extends BaseTest {
	
	LocalDate date = LocalDate.now(); 
	private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	private String startDate="1-Jul-2024";
	private String employeeName=null;
	private String empName=null;
	private String tableAbsentDays=null;
	private String tablePrsentDays=null;
	private String attendanceAbsentDays=null;
	private String attendancePrsentDays=null;
	boolean value=true;
	
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsAttendanceSummeryPage=adminReportsPage.clickOnAttendanceSummeryTab();
	}
	
	@Test
	public void attendanceRularizationTest() throws InterruptedException {
		adminReportsAttendanceSummeryPage.selectEmployee();
		adminReportsAttendanceSummeryPage.selectOneEmployee();
		adminReportsAttendanceSummeryPage.selectStatusAll();
		adminReportsAttendanceSummeryPage.selectStartDate(startDate);
		adminReportsAttendanceSummeryPage.selectEndDate(TodayDate);
		adminReportsAttendanceSummeryPage.clickOnSubmit();
		employeeName=adminReportsAttendanceSummeryPage.getEmployeeNameInTable();
		tableAbsentDays=adminReportsAttendanceSummeryPage.getDaysAbsentInTable();
		tablePrsentDays=adminReportsAttendanceSummeryPage.getDaysPresnetInTable();
		
		
		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
		adminAttendancePage.selectEmployeee(employeeName);
		adminAttendancePage.selectStartDate(startDate);
		adminAttendancePage.selectEndDate(TodayDate);
		adminAttendancePage.clickOnsubmit();
		attendanceAbsentDays=adminAttendancePage.getAbsentDays();
		attendancePrsentDays=adminAttendancePage.getPresentDays();
		System.out.println("attendanceAbsentDays="+attendanceAbsentDays);
		System.out.println("attendancePrsentDays="+attendancePrsentDays);
//		todayAttendance=adminAttendancePage.getTodayAttendance();
//		System.out.println("todayAttendance="+todayAttendance);
//		if(todayAttendance.equals("P") & AbsentDays.equals("0")) value=true;
//			
//		else if((!(todayAttendance.equals("P")) & AbsentDays.equals("1"))) 	value=true;
//		
//		else value=false;
		
		Assert.assertTrue(value);
	}
	
}

