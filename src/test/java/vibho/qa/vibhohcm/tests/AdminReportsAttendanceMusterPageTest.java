package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminReportsAttendanceMusterPageTest extends BaseTest {

	LocalDate date = LocalDate.now(); 
	private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	private String startDate="1-Jul-2024";
	private String employeeName=null;
	private String empName=null;
	private String dayOfJoining=null;
	private String tablePrsentDay=null;
	private String attendanceDay=null;
	boolean value=true;


	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminReportsPage = adminHomePage.clickOnReports();
		adminReportsAttendanceMusterPage=adminReportsPage.clickOnAttendanceMusterTab();
	}

	@Test
	public void attendanceRularizationTest() throws InterruptedException {
		adminReportsAttendanceMusterPage.selectEmployee();
		adminReportsAttendanceMusterPage.selectOneEmployee();
		adminReportsAttendanceMusterPage.selectStatusAll();
		adminReportsAttendanceMusterPage.selectStartDate(startDate);
		adminReportsAttendanceMusterPage.selectEndDate(TodayDate);
		adminReportsAttendanceMusterPage.clickOnSubmit();
		employeeName=adminReportsAttendanceMusterPage.getEmployeeNameInTable();
		dayOfJoining=adminReportsAttendanceMusterPage.getDateOfJoiningInTable();
		tablePrsentDay=adminReportsAttendanceMusterPage.getAttendanceDateInTable();


		adminAttendancePage = adminHomePage.clickOnAttendanceTab();
		adminAttendancePage.selectEmployeee(employeeName);
		adminAttendancePage.selectStartDate(tablePrsentDay);
		adminAttendancePage.selectEndDate(tablePrsentDay);
		adminAttendancePage.clickOnsubmit();
		attendanceDay=adminAttendancePage.getPresentOrNot();
		System.out.println("present or not date"+attendanceDay);

		if(attendanceDay.equals("P")) value=true;
		else value=false;

		Assert.assertTrue(value);
	}
}
