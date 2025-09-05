package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminSupportPageTest extends BaseTest {
	String name=testUtil.generateRandomText(5);
	
	
	@BeforeClass
	public void runThisTest() throws InterruptedException {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminSupportPage= adminHomePage.clickOnSupprt();
		
	}
	
	@Test(priority = 1)
	public void raiseATicketTest() throws InterruptedException {
		//adminSupportPage.enterFullName("name-"+name);
		adminSupportPage.enterCompanyName("comp-"+name);
		//adminSupportPage.enterSupportEmail("name-"+name+"@gmail.com");
		adminSupportPage.selectHelpTopic();
		adminSupportPage.enterSupportSubject("it's a summery of subject");
		adminSupportPage.selectPriority();
		adminSupportPage.clickOnSubmitButton();
		Assert.assertTrue(adminSupportPage.isSuccessMessageAfterRaiseTicket());
		
	}
	@Test(priority = 2)
	public void ticketForOthers() throws InterruptedException {
		adminSupportPage.clickOnTicketForOthers();
		adminSupportPage.enterFullName("name-"+name);
		adminSupportPage.enterCompanyName("comp-"+name);
		adminSupportPage.enterSupportEmail("name-"+name+"@gmail.com");
		adminSupportPage.selectHelpTopic();
		adminSupportPage.enterSupportSubject("it's a summery of subject");
		adminSupportPage.selectPriority();
		adminSupportPage.clickOnSubmitButton();
		Assert.assertTrue(adminSupportPage.isSuccessMessageAfterRaiseTicket());
		
	}
	
	@Test(priority = 3)
	public void ticketStatusTest() throws InterruptedException {
		adminSupportPage.clickOnTicketStatus();
		Assert.assertTrue(adminSupportPage.checkTableDatePresentOrNot());
		
	}

}
