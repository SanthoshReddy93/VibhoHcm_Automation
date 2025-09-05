package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;


public class EmployeeSupportPageTest extends BaseTest {
	
	String Phnumber="9"+testUtil.generateRandomNumberAsString(9);
	String fullName=testUtil.generateRandomText(6);
	String comments;
	String company=testUtil.generateRandomText(6);

	
	@BeforeClass
	public void runThisTest() throws InterruptedException {  
		employeeHomePage = loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(),prop.getProperty("employeePassword").trim());
		//Thread.sleep(5000);
		employeeSupportPage=employeeHomePage.clickOnSupportTab();
	}

	//Raise a Ticket
	@Test(priority = 1)
	public void employeesupportTicketForMySelf() throws InterruptedException {
		comments=testUtil.generateRandomText(30);
        employeeSupportPage.clickRaiseATicketButton();
        //employeeSupportPage.clickTicketForMyselfButton();
        //employeeSupportPage.enterEmployeeFullName(fullName);
        employeeSupportPage.enterCompanyName(company);
        //employeeSupportPage.enterEmployeeCompanyEmailId(testUtil.getRandomEmail());
        employeeSupportPage.enterEmployeePhoneNumber(Phnumber);
        employeeSupportPage.selectHelpTopicByClicks();
        employeeSupportPage.enterSubjectName(comments);
        employeeSupportPage.enterDescription(comments);
        String priority=employeeSupportPage.selectPriorityByClicks();
        System.out.println(priority);
        employeeSupportPage.clickSubmitButton();
        employeeSupportPage.clickTicketStatusButton();
        
        Assert.assertTrue(employeeSupportPage.checkingTicketFoundStatusAsOpen(comments));
        
        

	}
	@Test(priority = 2)
	public void employeesupportTicketForOthers() throws InterruptedException {
		 	employeeSupportPage.clickRaiseATicketButton();
	        employeeSupportPage.clickTicketForOthersButton();
	        employeeSupportPage.enterEmployeeFullName(fullName);
	        employeeSupportPage.enterCompanyName(company);
	        employeeSupportPage.enterEmployeeCompanyEmailId(testUtil.getRandomEmail());
	        employeeSupportPage.enterEmployeePhoneNumber(Phnumber);
	        employeeSupportPage.selectHelpTopicByClicks();
	        employeeSupportPage.enterSubjectName(comments);
	        employeeSupportPage.enterDescription(comments);
	        String priority=employeeSupportPage.selectPriorityByClicks();
	        System.out.println(priority);
	        employeeSupportPage.clickSubmitButton();
	        employeeSupportPage.clickTicketStatusButton();
	        //employeeSupportPage.checkingTicketFoundStatusAsOpen(comments);
	        Assert.assertTrue(employeeSupportPage.checkingTicketFoundStatusAsOpen(comments));

	}

	//Ticket Status
	@Test(priority = 3)
	public void employeesupportTicketStatus() throws InterruptedException {
	}
}