package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeRegularizationPageTest extends BaseTest {

	LocalDate date = LocalDate.now(); 
	private String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	String reason=testUtil.generateRandomText(4);
	private String endDate="21-Nov-2024";

	@BeforeClass
	public void runThisTest() {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
	}

	@Test(priority = 1)
	public void applyEmployeeRegularization() throws InterruptedException {
		employeeRegularizationPage=employeeHomePage.clickOnRegularizationTab();
		employeeRegularizationPage.clickApplyRegularizationButton();
		employeeRegularizationPage.regularizationDate(Date);
		employeeRegularizationPage.enterRegularizationReason(reason);
		employeeRegularizationPage.clickSubmitButton();
		employeeRegularizationPage.isSuccessMessageDisplayedAfterApply();
		employeeRegularizationPage.clickOkButton();
	}
	@Test(priority = 2)
	public void afterRegularizationApprovedTest() throws InterruptedException {
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminAttendancePage=adminHomePage.clickOnAttendanceTab();
		adminRegularizationPage=adminAttendancePage.clickOnRegularizationTab();
	 
		Assert.assertTrue(adminRegularizationPage.afterRegularizationApproved());
	}
	
}

