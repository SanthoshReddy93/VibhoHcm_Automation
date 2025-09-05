package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminFreezeTimesheetPageTest extends BaseTest {
	
	private String clientName= "Vibho";//"Self";//"Vibho";//"SELF"
	private String startDate="1-Jan-2024";
	//private String endDate="31-Jul-2024";
	LocalDate date = LocalDate.now(); 
	private String endDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));//"31-Jul-2024";
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminTimesheetPage = adminHomePage.clickOnTimeSheetTab();
		adminFreezeTimesheetPage = adminTimesheetPage.clickOnFreezeTimesheetTab();
			
	}

	@Test(priority = 1)
	public void freezeTimesheetTest() {
		adminFreezeTimesheetPage.selectClient(clientName);
		adminFreezeTimesheetPage.selectStartDate(startDate);
		adminFreezeTimesheetPage.selectEndDate(endDate);
		adminFreezeTimesheetPage.selectRandomEmployee();
		adminFreezeTimesheetPage.selectFreezeEmployee();
		adminFreezeTimesheetPage.clickOnSubmit();
		Assert.assertTrue(adminFreezeTimesheetPage.clickOnOKButton());
	}
	@Test(priority = 2)
	public void unFreezeTimesheetTest() {
		adminFreezeTimesheetPage.selectClient(clientName);
		adminFreezeTimesheetPage.selectStartDate(startDate);
		adminFreezeTimesheetPage.selectEndDate(endDate);
		adminFreezeTimesheetPage.selectOneEmployee();
		adminFreezeTimesheetPage.selectUnFreezeEmployee();
		adminFreezeTimesheetPage.clickOnSubmit();
		Assert.assertTrue(adminFreezeTimesheetPage.clickOnOKButton());
	}
	@Test(priority = 3)
	public void checkMondatoryfieldsTimesheetTest() {
		adminFreezeTimesheetPage.clickOnSubmit();
		Assert.assertTrue(adminFreezeTimesheetPage.valuRequired());
		Assert.assertTrue(adminFreezeTimesheetPage.clickOnCancel());
	}
}
