package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.pages.EmployeeDashboardPage;

public class EmployeeAttendancePageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	private String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	@BeforeClass
	public void runThisTest() {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
	}

	@Test(priority = 1)
	public void employeeAttendance() throws InterruptedException {
		employeeAttendancePage=employeeHomePage.clickOnAttendanceTab();
		employeeAttendancePage.selectFromDate(Date);
		employeeAttendancePage.selectEndDate(Date);
		employeeAttendancePage.clickSubmitButton();
		Thread.sleep(2000);
		Assert.assertTrue(employeeAttendancePage.isTableDataDispaying());

		//employeeHomePage.clickOnDashboardTab();
		employeeDashboardPage=employeeHomePage.clickOnDashboardTab();
		employeeDashboardPage.clickCheckInOutButton();
		Thread.sleep(6000);
		employeeHomePage.clickOnAttendanceTab();
		employeeAttendancePage = employeeHomePage.clickOnAttendanceTab();
		employeeAttendancePage.selectFromDate(Date);
		employeeAttendancePage.selectEndDate(Date);
		employeeAttendancePage.clickSubmitButton();
		Thread.sleep(5000);
		Assert.assertTrue(employeeAttendancePage.isTableDataDispaying()); 
		Thread.sleep(5000);
		//employeeAttendancePage.clickViewAttendanceButton();
	}

	@Test(priority = 2)
	public void AdminAttendance() throws InterruptedException {
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminAttendancePage=adminHomePage.clickOnAttendanceTab();
		adminAttendancePage.clickOnEmployeeTab();
		adminAttendancePage.searchANdSelectEmployee(prop.getProperty("employeeId").trim()); 
		adminAttendancePage.clickOnsubmit();
		Thread.sleep(5000);
		Assert.assertTrue(employeeAttendancePage.isTableDataDispaying());
	}
}
