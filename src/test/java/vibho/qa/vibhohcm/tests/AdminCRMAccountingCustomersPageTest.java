package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminCRMAccountingCustomersPageTest extends BaseTest {
	String custName="cust_"+testUtil.generateRandomText(6);
	String custEmail=custName+"@gmail.com";
	LocalDate date = LocalDate.now(); 
	String fullName="Auto_"+testUtil.generateRandomText(6);
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(),
				prop.getProperty("password").trim());
		adminCRMPage = adminHomePage.clickOnCRMTab();
		adminCRMAccountingCustomersPage = adminCRMPage.clickOnAccountingTab();
	}
	
	@Test(priority = 1)
	public void createNewCustomer() throws InterruptedException {
		adminCRMAccountingCustomersPage.clickOnNewCustomer();
		adminCRMAccountingCustomersPage.enterFristName(custName);
		adminCRMAccountingCustomersPage.enterEmail(custEmail);
		adminCRMAccountingCustomersPage.listOfCurrencey();
		adminCRMAccountingCustomersPage.clickOnSave();
		Assert.assertTrue(adminCRMAccountingCustomersPage.isSuccessMessageDisplayedAfterCreateCustomer());
	}
	@Test(priority = 2)
	public void editCustomer() throws InterruptedException {
		adminCRMAccountingCustomersPage.clickOnEdit();
		adminCRMAccountingCustomersPage.selectTitle();
		adminCRMAccountingCustomersPage.clickOnSave();
		Assert.assertTrue(adminCRMAccountingCustomersPage.isSuccessMessageDisplayedAfterUpdateCustomer());
		
	}
	@Test(priority = 3)
	public void supportTest() throws InterruptedException {
		adminCRMAccountingCustomersPage.clickOnSupport();
		//adminCRMAccountingCustomersPage.enterFullName(fullName);
		adminCRMAccountingCustomersPage.enterCompanyName(custName);
		//adminCRMAccountingCustomersPage.enterSupportEmail(custEmail);
		adminCRMAccountingCustomersPage.selectHelpTopic();
		adminCRMAccountingCustomersPage.enterSupportSubject("it's a summery of subject");
		adminCRMAccountingCustomersPage.selectPriority();
		adminCRMAccountingCustomersPage.clickOnSubmitButton();
		Assert.assertTrue(adminCRMAccountingCustomersPage.isSuccessMessageAfterRaiseTicket());
		
	}

}
