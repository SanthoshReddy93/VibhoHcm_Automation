package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMAccountingExpensesPageTest extends BaseTest {
	String custName="cust_"+testUtil.generateRandomText(4);
	String custEmail=custName+"@gmail.com";
	//String QuoteDate=testUtil.generateRandomNextCalendarDate();
	LocalDate date = LocalDate.now(); //MM/DD/YYYY 
	String QuoteDate=date.format(DateTimeFormatter.ofPattern("MM/DD/YYYY"));
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminCRMPage = adminHomePage.clickOnCRMTab();
		adminCRMAccountingCustomersPage = adminCRMPage.clickOnAccountingTab();
		adminCRMAccountingExpensesPage = adminCRMAccountingCustomersPage.clickOnExpensesTab();
	}
	@Test
	public void createExpencess() throws InterruptedException {
		adminCRMAccountingExpensesPage.clickOnNewExpences();
		adminCRMAccountingExpensesPage.selectDate();
		adminCRMAccountingExpensesPage.selectExpencessAccount();
		adminCRMAccountingExpensesPage.sendExpencesAmount("30000");
		adminCRMAccountingExpensesPage.selectPaidThrough();
		adminCRMAccountingExpensesPage.selectVendor();
		adminCRMAccountingExpensesPage.doClickOnSaveExpences();
		Assert.assertTrue(adminCRMAccountingExpensesPage.isMessageDisplayedAfterCreateExpences());
	}
}
