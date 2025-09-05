package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadUtil;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.pages.AdminResignationsPage;
import vibho.qa.vibhohcm.pages.EmployeeResignationsPage;

public class EmployeeResignationPageTest extends BaseTest {

	String ResignationReason;
	private  String EmployeePersonalEmail=testUtil.getRandomEmail();
	String ResignationComments=testUtil.generateRandomText(5);
	//String Username ="DEV "+testUtil.generateRandomNumberAsString(2)+" ";
	String employeeId="dev311";
	String employeePassword="123456";
	//String Password="+root+;
	String withdraw="withdraw";
	@Test(priority=1)
	public void  EmployeeResignationPageTest()throws InterruptedException {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(employeeId, employeePassword);
		employeeResignationPage=employeeHomePage.clickOnResignationsTab();
		employeeResignationPage.clickApplyResignationButton();
		ResignationReason=employeeResignationPage.selectResignationReasonRandomlyByIndexAndGetText();
		employeeResignationPage.enterEmployeePersonalEmailId(EmployeePersonalEmail);
		employeeResignationPage.choosingAttachementDocumentOfEmployee("santhosh png.png");
		employeeResignationPage.enterResignationComments(ResignationComments);
		employeeResignationPage.clickSubmitButton();
		Assert.assertTrue(employeeResignationPage.isSuccessMessageDisplayedAfterSubmit());
		if(employeeResignationPage.isSuccessMessageDisplayedAfterSubmit()) {
			employeeResignationPage.clickOkButton();

			employeeHomePage.clickLogoutButton1();
			adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
			adminResignationsPage=adminHomePage.clickOnResignationsTab();
		}
	}
	@Test(priority = 2)
	public void exitInterViewTest() throws InterruptedException {
		adminResignationsPage.clickOnEmployee();
		adminResignationsPage.searchAndSelectEmployee(employeeId);
		adminResignationsPage.clickOnSubmitButton();
		adminResignationsPage.changePendingStatus();
		adminResignationsPage.selectEIStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		Assert.assertTrue(adminResignationsPage.clickOnOKButton());
	}
	@Test(priority = 3)
	public void pendingToEixtinterviewToPendingTest() {
		adminResignationsPage.clickOnEmployee();
		adminResignationsPage.searchAndSelectEmployee(employeeId);
		adminResignationsPage.clickOnSubmitButton();
		adminResignationsPage.clickExitInterViewTab();
		adminResignationsPage.selectPendingStatusFromEI();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		Assert.assertTrue(adminResignationsPage.clickOnOKButton());
	}

	@Test(priority = 4) 
	public void withDrawStatusTest() throws InterruptedException {
		adminResignationsPage.clickOnEmployee();
		adminResignationsPage.searchAndSelectEmployee(employeeId);
		adminResignationsPage.clickOnSubmitButton();
		adminResignationsPage.selectWithdrawStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		adminResignationsPage.clickOnOKButton();

		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(employeeId, employeePassword);
		employeeResignationPage=employeeHomePage.clickOnResignationsTab();
		employeeResignationPage.clickApplyResignationButton();
		ResignationReason=employeeResignationPage.selectResignationReasonRandomlyByIndexAndGetText();
		employeeResignationPage.enterEmployeePersonalEmailId(EmployeePersonalEmail);
		employeeResignationPage.choosingAttachementDocumentOfEmployee("santhosh png.png");
		employeeResignationPage.enterResignationComments(ResignationComments);
		employeeResignationPage.clickSubmitButton();
		Assert.assertTrue(employeeResignationPage.isSuccessMessageDisplayedAfterSubmit());
		if(employeeResignationPage.isSuccessMessageDisplayedAfterSubmit()) {
			employeeResignationPage.clickOkButton();
		}
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminResignationsPage=adminHomePage.clickOnResignationsTab();
		adminResignationsPage.clickOnclearAll();
		adminResignationsPage.clickOnEmployee();
		adminResignationsPage.searchAndSelectEmployee(employeeId);
		adminResignationsPage.clickOnSubmitButton();
		Thread.sleep(5000); 
		adminResignationsPage.changePendingStatus1();
		adminResignationsPage.selectApprovedStatusFromPending();
		adminResignationsPage.clickOnYesForStatusChanged();
		adminResignationsPage.commentsForStatusChanged();
		adminResignationsPage.saveComments();
		adminResignationsPage.clickOnOKButton();
    	adminResignationsPage.clickOnApprovedTabCheckData(); 
		
	
	}
}


