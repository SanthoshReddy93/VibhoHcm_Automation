package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMAccountingInvoicePageTest extends BaseTest {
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
		adminCRMAccountingInvoicePage = adminCRMAccountingCustomersPage.clickOnInvoiceTab();
	}
	
	@Test
	public void createNewQuotes() throws InterruptedException {
		adminCRMAccountingInvoicePage.clickOnNewInvoice();
		adminCRMAccountingInvoicePage.selectCustomerName();
		adminCRMAccountingInvoicePage.selectDate(QuoteDate);
		adminCRMAccountingInvoicePage.selectItem();
		adminCRMAccountingInvoicePage.enterDiscount();
		adminCRMAccountingInvoicePage.clickOnSaveAndSendButton();
		adminCRMAccountingInvoicePage.clickOnSignButton();
		adminCRMAccountingInvoicePage.clickOnProceedButton();
		Assert.assertTrue(adminCRMAccountingInvoicePage.isMessageDisplayedAfterCreateInvoice());
	}

}
