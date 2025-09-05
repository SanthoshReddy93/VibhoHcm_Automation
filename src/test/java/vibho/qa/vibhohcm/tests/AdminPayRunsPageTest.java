package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminPayRunsPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	private String payDate="28-Mar-2024";
	private String date=null;
	
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage= adminHomePage.clickOnPayRoll();
		adminPayRunsPage=adminPayrollPage.clickPayRunsTab();
		
	}
	
	@Test(priority = 1)
	public void addPayRunTest() throws InterruptedException {
		adminPayRunsPage.clickOnAddPayRun();
		adminPayRunsPage.selectMonth();
		//adminPayRunsPage.getTheMonthAndYear();
		adminPayRunsPage.clickOnSelectPayDate(payDate);
		adminPayRunsPage.clickOnApplicableToAll();
		adminPayRunsPage.selectNoToAllemployee();
		adminPayRunsPage.clickOnOneEmployeeContainer();
		adminPayRunsPage.clickOnSaveButton();
		//Assert.assertTrue(adminPayRunsPage.isSuccessMessageDisplayedAfterPayRun());
		adminPayRunsPage.clickOnOkButton();
		adminPayRunsPage.clickOnNextButton();
		adminPayRunsPage.clickOnProcessPayRoll();
		adminPayRunsPage.clickOnYesButton();
		adminPayRunsPage.clickOnSubmittButton();

	}
	@Test(priority = 2)
	public void payrRunTest() throws InterruptedException {
		adminPayRunsPage.clickOnPaymentStatusContainer();
		adminPayRunsPage.clickOnInprogess();
		date=adminPayRunsPage.getDateFromTable();
		adminPayRunsPage.clickOnActionsButton();
		adminPayRunsPage.clickOnProcessButton();
		adminPayRunsPage.clickOnYesButton();
		
	}
	@Test(priority = 3)
	public void paySlipTest() throws InterruptedException {
		adminPaySlipPage=adminPayrollPage.clickPayslipTab();
		adminPaySlipPage.selectMonth(date);
		adminPaySlipPage.clickOnSubmit();
		Assert.assertTrue(adminPaySlipPage.tableData()>1);
	}
	

}
