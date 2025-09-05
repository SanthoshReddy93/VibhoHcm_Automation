package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.testutils.TestUtil;

public class AdminTimesheetPageTest extends BaseTest {
	
	private String clientName= "Vibho";//"Vibho";//"Self";//"Vibho";//"SELF"
	private String startDate="1-Jan-2024";//TestUtil.generateRandomNextCalendarDate();//"1-Jan-2024";
	LocalDate date = LocalDate.now(); 
	private String endDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));//"31-Jul-2024";
	private String allEmp="All";
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminTimesheetPage = adminHomePage.clickOnTimeSheetTab();
			
	} 

	@Test(priority = 1)
	public void viewTimesheet() throws InterruptedException {
		adminTimesheetPage.selectClient(clientName);
		adminTimesheetPage.selectStartDate(startDate);
		adminTimesheetPage.selectEndDate(endDate);
		adminTimesheetPage.selectAllEmployee(allEmp);
		adminTimesheetPage.clickOnView();
		adminTimesheetPage.clickOnApprove();
		Assert.assertTrue(adminTimesheetPage.clickOnYesForApproved());
		//Assert.assertTrue(adminTimesheetPage.clickOnOKButton());
	}
	@Test(priority = 2)
	public void approvedEmployeeTimesheetTest() throws InterruptedException {
		adminTimesheetPage.selectClient(clientName);
		adminTimesheetPage.selectStartDate(startDate);
		adminTimesheetPage.selectEndDate(endDate);
		Assert.assertTrue(adminTimesheetPage.checkEmployeeStatusApprovedOrNot());
				
	}
	@Test(priority = 3)
	public void checkemployeeDetailsTimesheetTest() {
		adminTimesheetPage.selectClient(clientName);
		adminTimesheetPage.selectStartDate(startDate);
		adminTimesheetPage.selectEndDate(endDate);
		adminTimesheetPage.selectSingleEmployee();
		adminTimesheetPage.clickOnView();
		Assert.assertTrue(adminTimesheetPage.checkEmployeeDetails());
	}
	
	
}
