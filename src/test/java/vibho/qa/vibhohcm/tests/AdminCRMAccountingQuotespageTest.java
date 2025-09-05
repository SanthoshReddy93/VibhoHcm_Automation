package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMAccountingQuotespageTest extends BaseTest {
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
		adminCRMAccountingQuotespage = adminCRMAccountingCustomersPage.clickOnQuotesTab();
	}
	
	@Test(priority = 1)
	public void createNewQuotes() throws InterruptedException {
		adminCRMAccountingQuotespage.clickOnNewQuotes();
		adminCRMAccountingQuotespage.selectCustomerName();
		adminCRMAccountingQuotespage.selectDate(QuoteDate);
		adminCRMAccountingQuotespage.selectItem();
		adminCRMAccountingQuotespage.enterDiscount();
		adminCRMAccountingQuotespage.clickOnSaveAndSendButton();
		Assert.assertTrue(adminCRMAccountingQuotespage.isMessageDisplayedAfterCreateQuote());
	}
	@Test(priority = 2)
	public void editQuotes() throws InterruptedException {
		adminCRMAccountingQuotespage.clickOnquotes();
		adminCRMAccountingQuotespage.clickOnconvertToInvoiceButton();
		adminCRMAccountingQuotespage.clickOnSaveAndSendInvoceButton();
		adminCRMAccountingQuotespage.clickOnSignButton();
		adminCRMAccountingQuotespage.clickOnProceedButton();
		Assert.assertTrue(adminCRMAccountingQuotespage.isMessageDisplayedAfterCreateInvoice());
	}

}
