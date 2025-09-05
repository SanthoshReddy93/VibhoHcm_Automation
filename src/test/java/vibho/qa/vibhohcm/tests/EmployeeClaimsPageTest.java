package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import vibho.qa.vibhohcm.base.BaseTest;
 
public class EmployeeClaimsPageTest extends BaseTest {

	String employeeClaimAmount="4"+testUtil.generateRandomNumberAsString(2);
	String generateCurrentDate="5-February-2025";//testUtil.generateCurrentDate
	String claimComments=testUtil.generateRandomText(4);
	String claimComments1="February";

	//private String TodayDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	private String date="Feb-2025";
	
	@Test (priority = 1) 
	public void employeeClaimsPageTest() throws InterruptedException{

		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeClaimsPage=employeeHomePage.clickOnClaimsTab();
		 for (int i = 0; i < 3; i++) {
		employeeClaimsPage.clickOnAddClaimsButton();
		employeeClaimsPage.selectClaimTypeRandomlyByIndexAndGetText();
		employeeClaimsPage.selectClaimDate(generateCurrentDate);
		Thread.sleep(2000);
		employeeClaimsPage.enterClaimAmount(employeeClaimAmount);
		employeeClaimsPage.enterComments(claimComments1);
		Thread.sleep(2000);
		employeeClaimsPage.choosingSupportingDocument("santhosh.jpg");
		employeeClaimsPage.clickSaveButton();
		Assert.assertTrue(employeeClaimsPage.isSuccessMessageDisplayedAfterSubmit());
		if(employeeClaimsPage.isSuccessMessageDisplayedAfterSubmit()) {
			employeeClaimsPage.clickOkButton();
		}
		 }
		Thread.sleep(2000);
		employeeClaimsPage.clickExpandableSearchButton();
		Thread.sleep(2000);
		employeeClaimsPage.enterSearchKeyInSearchBar(employeeClaimAmount);
		Thread.sleep(2000);
		employeeClaimsPage.clickCancelButton();
		Assert.assertTrue(employeeClaimsPage.isSuccessAlertDisplayedAfterCancel());
		if(employeeClaimsPage.isSuccessAlertDisplayedAfterCancel()) {
			employeeClaimsPage.clickYesButton();
		}
		Assert.assertTrue(employeeClaimsPage.isCancelSuccessMessageDisplayedAfterCancel());
		if(employeeClaimsPage.isCancelSuccessMessageDisplayedAfterCancel()) {
			employeeClaimsPage.clickOkCancelButton();
		}
		 
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminClaimsPage=adminHomePage.clickOnClaimsTab();
	}

	@Test(priority = 2)
	public void doActionApprovedTest() throws Exception {
	    adminClaimsPage.selectDate1(date); 
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnApprove();
		adminClaimsPage.ClickOnYesButton();
		adminClaimsPage.enterApprovedComments();
		adminClaimsPage.clickOnSaveAfterApprovedOrRejected();
	    adminClaimsPage.clickOnOkSaveAfterApprovedOrRejected();
	}

	@Test(priority = 3)
	public void CheckDataPresenceAfterApprovedAndClickOnPay() throws Exception {
		adminClaimsPage.selectDate1(date);
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnApproveTab();
		adminClaimsPage.clickOnPayButton();
		adminClaimsPage.ClickOnYesButton();
		Thread.sleep(4000);
		adminClaimsPage.selectDate1(date);
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnPayTab();
		Thread.sleep(2000); 
Assert.assertEquals(adminClaimsPage.isClaimAmountDisplayedOrNot(employeeClaimAmount), true); 
		}
	@Test(priority = 4)
	public void doActionRejectTest() throws Exception {
		adminClaimsPage.selectDate1(date);
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnReject();
		adminClaimsPage.ClickOnYesButton();
		adminClaimsPage.enterRejectedComments();
		adminClaimsPage.clickOnSaveAfterApprovedOrRejected();
		Assert.assertTrue(adminClaimsPage.clickOnOkSaveAfterApprovedOrRejected());
	}
	@Test(priority = 5) 
	public void checkDataInRejectedTab() throws Exception { 
		adminClaimsPage.selectDate1(date);
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		Thread.sleep(2000);
		Assert.assertTrue(adminClaimsPage.gotoRejectTab());
		adminClaimsPage.clickRejectTab();
		Thread.sleep(2000);
		Assert.assertEquals(adminClaimsPage.isClaimAmountDisplayedOrNot2(employeeClaimAmount), true);  
		}
	@Test(priority = 6)
	public void checkDataInCancelTab() throws Exception {
		adminClaimsPage.selectDate1(date);
		adminClaimsPage.clickOnEmployeeTab();
		Thread.sleep(2000);
		adminClaimsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminClaimsPage.clickOnSubmitButton();
		adminClaimsPage.clickOnCancelledTab();
		Thread.sleep(4000); 
		Assert.assertEquals(adminClaimsPage.isClaimAmountDisplayedOrNot3(employeeClaimAmount),true);
	}
}
