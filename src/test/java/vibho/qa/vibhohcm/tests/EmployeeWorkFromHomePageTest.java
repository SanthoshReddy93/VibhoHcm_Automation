package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeeWorkFromHomePageTest extends BaseTest {
	LocalDate date = LocalDate.now(); 
	String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	//	String randomDate=testUtil.generateRandomNextCalendarDate();
	String Reason=testUtil.generateRandomText(7);


	@Test(priority = 1)
	public void applyWrokFromHome() throws InterruptedException {
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeWorkFromHomePage=employeeHomePage.clickOnWrokfromHomeTab();
		employeeWorkFromHomePage.clickApplyWrokFromHomeButton();
		employeeWorkFromHomePage.selectStartDate(Date);
		employeeWorkFromHomePage.selectEndDate(Date);
		employeeWorkFromHomePage.enterWrokFromHomeReason(Reason);
		employeeWorkFromHomePage.clickApplyButton();
		Assert.assertTrue(employeeWorkFromHomePage.isSuccessMessageDisplayedAfterApply());
		if(employeeWorkFromHomePage.isSuccessMessageDisplayedAfterApply()) {
			employeeWorkFromHomePage.clickOkButton();

			employeeHomePage.clickLogoutButton1();
			adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
			adminLeavesPage=adminHomePage.clickOnLeavesTab();
			adminWorkFromHomeHistoryPage =adminLeavesPage.clickOnWorkFromHomeHistoryButton();
			adminWorkFromHomeHistoryPage.clickOnEmployee();
			adminWorkFromHomeHistoryPage.searchAndSelectEmployee(prop.getProperty("employeeId").trim());
			adminWorkFromHomeHistoryPage.clickOnSearch();
			adminWorkFromHomeHistoryPage.clickOnActions();
			adminWorkFromHomeHistoryPage.clickOnApprove();
			adminWorkFromHomeHistoryPage.clickOnYesForStatusChanged();
			adminWorkFromHomeHistoryPage.clickOnOkStatusChanged();
			adminHomePage.clickLogoutButton();
			employeeHomePage = loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
			employeeWorkFromHomePage = employeeHomePage.clickOnWrokfromHomeTab();
			employeeWorkFromHomePage.clickExpandableSearchButton();
			employeeWorkFromHomePage.enterSearchKeyInSearchBar(Reason);
			
		}	
	}
}