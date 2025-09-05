package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeePaySlipsPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	private String payDate="30-Sep-2024";
	private String month="Sep-2024";
	private String date=null;
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPayrollPage=adminHomePage.clickOnPayRoll();
		adminPayRunsPage=adminPayrollPage.clickPayRunsTab();
	}
	@Test(priority = 1)
	public void addPayRunTest() throws InterruptedException {
		adminPayRunsPage.clickOnAddPayRun();
		adminPayRunsPage.selectMonth2(month); 
		adminPayRunsPage.clickOnSelectPayDate(payDate);
		adminPayRunsPage.clickOnApplicableToAll();
		adminPayRunsPage.selectNoToAllemployee();
		Thread.sleep(4000);
		adminPayRunsPage.clickOnSelectEmployee();
		Thread.sleep(4000);
		adminPayRunsPage.enterSearchKeyInSearchBar(prop.getProperty("employeeId").trim());
		Thread.sleep(4000);
		adminPayRunsPage.selectOnAllCheckBox();
		Thread.sleep(4000); 
		adminPayRunsPage.selectLopTypeRandomlyByIndexAndGetText();
		Thread.sleep(4000);
		adminPayRunsPage.clickOnSaveButton();
	    Assert.assertTrue(adminPayRunsPage.isSuccessMessageDisplayedAfterPayRun());
		adminPayRunsPage.clickOnOkButton(); 
		adminPayRunsPage.clickOnNextButton();
		adminPayRunsPage.clickOnProcessPayRoll();
		adminPayRunsPage.clickOnYesButton();
		adminPayRunsPage.clickOnSubmittButton();
	}
	@Test(priority = 2)
	public void payrRunProcessedTest() throws InterruptedException {
		adminPayRunsPage.clickOnPaymentStatusContainer();
		adminPayRunsPage.clickOnInprogess();
		adminPayRunsPage.clickOnActionsButton();
		adminPayRunsPage.clickOnProcessButton();
		adminPayRunsPage.clickOnYesButton();
		//adminPayRunsPage.clickOnSortingPayDate();
		//date=adminPayRunsPage.getDateFromTable();
	}
	@Test(priority = 3) 
	public void employeePaySlipTest() throws InterruptedException {
		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeePaySlipsPage=employeeHomePage.clickOnPaySlipsTab();
		employeePaySlipsPage.clickExpandableSearchButton();
		employeePaySlipsPage.enterSearchKeyInSearchBar(payDate);
		//Assert.assertTrue(employeePaySlipsPage.tableData()>1);
	}
}

