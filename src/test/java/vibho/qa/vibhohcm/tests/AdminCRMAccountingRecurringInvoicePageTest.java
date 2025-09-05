package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMAccountingRecurringInvoicePageTest extends BaseTest {
	String custName="cust_"+testUtil.generateRandomText(4);
	String custEmail=custName+"@gmail.com";
	//String QuoteDate=testUtil.generateRandomNextCalendarDate();
	LocalDate date = LocalDate.now(); //MM/DD/YYYY 
	String QuoteDate=date.format(DateTimeFormatter.ofPattern("MM/DD/YYYY"));
	private String startDate=date.format(DateTimeFormatter.ofPattern("d"));
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminCRMPage = adminHomePage.clickOnCRMTab();
		adminCRMAccountingCustomersPage = adminCRMPage.clickOnAccountingTab();
		adminCRMAccountingRecurringInvoicePage = adminCRMAccountingCustomersPage.clickOnRecurringInvoiceTab();
	}
	@Test
	public void createNewRecurringInvoice() throws InterruptedException {
		adminCRMAccountingRecurringInvoicePage.clickOnNewRecurringInvoice();
		adminCRMAccountingRecurringInvoicePage.selectCustomerName();
		adminCRMAccountingRecurringInvoicePage.selectDate(startDate);
		adminCRMAccountingRecurringInvoicePage.selectItem();
		adminCRMAccountingRecurringInvoicePage.enterDiscount();
		adminCRMAccountingRecurringInvoicePage.clickOnSaveAndSendButton();
//		adminCRMAccountingRecurringInvoicePage.clickOnSignButton();
//		adminCRMAccountingRecurringInvoicePage.clickOnProceedButton();
		Assert.assertTrue(adminCRMAccountingRecurringInvoicePage.isMessageDisplayedAfterGenerateInvoice());
	}

}
