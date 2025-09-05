package vibho.qa.vibhohcm.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeTimesheetPageTest extends BaseTest {

	LocalDate date = LocalDate.now(); 
	String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	String projectName="VibhoHCM";
	String trackedTime=testUtil.generateRandomNumberAsString(1);
	String description=testUtil.generateRandomText(6);
	String clientName= "SELF";//"Vibho";
	String allEmp="All";
	String generateCurrentDate="23-October-2024";

	@Test(priority = 1) 
	public void TimeSheetPage() throws InterruptedException {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeTimesheetPage=employeeHomePage.clickOnTimesheetTab();
		employeeTimesheetPage.selectFromDate(Date);
		employeeTimesheetPage.selectEndDate(Date);
		employeeTimesheetPage.clickSubmitButton();
		Thread.sleep(5000);
		employeeTimesheetPage.clickAddClientButton();
		employeeTimesheetPage.clickOnClient();
		Thread.sleep(2000);
		employeeTimesheetPage.clickOnDetailedTS();
		employeeTimesheetPage.enterProjectName(projectName);
		Thread.sleep(2000); 
		employeeTimesheetPage.enterTimeTracked(trackedTime);
		employeeTimesheetPage.selectCategoryTypeRandomlyByIndexAndGetText();
		employeeTimesheetPage.enterDescription(description);
		employeeTimesheetPage.clickSaveButton();
		employeeTimesheetPage.clickSubmitForApprovalButton();
		employeeTimesheetPage.clickOkButton();
	}
	@Test(priority = 2)
	public void approvedAdminTimesheetTest() throws InterruptedException {
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminTimesheetPage=adminHomePage.clickOnTimeSheetTab();
		adminTimesheetPage.selectClient(clientName);
		adminTimesheetPage.selectStartDate(Date);
		adminTimesheetPage.selectEndDate(Date);
		adminTimesheetPage.selectAllEmployee(allEmp);
		adminTimesheetPage.clickOnView();
		adminTimesheetPage.clickOnApprove();
		Assert.assertTrue(adminTimesheetPage.clickOnYesForApproved());
	}
	@Test(priority = 2)
	public void employeeTimesheetReportTest() throws InterruptedException {
		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeTimeSheetReportPage=employeeHomePage.clickOntimesheetReportTab();
		employeeTimeSheetReportPage.selectClient(clientName);
		employeeTimeSheetReportPage.selectStartDate(Date);
		employeeTimeSheetReportPage.selectEndDate(Date);
		employeeTimeSheetReportPage.clickSubmitButton();
		

	}
}
