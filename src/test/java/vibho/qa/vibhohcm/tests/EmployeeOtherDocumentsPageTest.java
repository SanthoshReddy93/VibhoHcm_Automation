package vibho.qa.vibhohcm.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.pages.AdminHomePage;
import vibho.qa.vibhohcm.pages.LoginPage;

public class EmployeeOtherDocumentsPageTest extends BaseTest{
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminEmployeePage= adminHomePage.clickOnEmployeeTab();
		adminEmployeeDocumentsPage= adminEmployeePage.clickOnEmployeeDocumentsTab();	
	}

	String documentTitle="Auto "+testUtil.generateRandomText(5)+" Doc";
	String employeeNameAndId;
	String template;
	String employeeCode;
	@Test(priority=1)
	public void addEmployeeDocumentTest() throws Exception{
		adminEmployeeDocumentsPage.clickAddDocumentButton();
		adminEmployeeDocumentsPage.enterDocumentTitle(documentTitle);
		adminEmployeeDocumentsPage.clickOnEmployeeTab();
		adminEmployeeDocumentsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		//employeeNameAndId= adminEmployeeDocumentsPage.selectEmployeeRandomlyByIndexAndGetText();
		//employeeCode=testUtil.gettingEmployeeCodeFromEmployeeName(employeeNameAndId);
		template=adminEmployeeDocumentsPage.selectTemplateRandomlyByIndexAndGetText();
		adminEmployeeDocumentsPage.clickSaveButton();
		if(adminEmployeeDocumentsPage.isSuccessMessageDisplayedAfterEmployeeDocumentsAdded()) {
			adminEmployeeDocumentsPage.clickOkButton();
		}

		adminEmployeeDocumentsPage.clickAddDocumentButton();
		adminEmployeeDocumentsPage.enterDocumentTitle(documentTitle);
		adminEmployeeDocumentsPage.clickOnEmployeeTab();
		adminEmployeeDocumentsPage.searchANdSelectEmployee(prop.getProperty("employeeId").trim());
		Thread.sleep(2000);
		adminEmployeeDocumentsPage.choosingDocumentOfEmployee("santhosh png.png");
		adminEmployeeDocumentsPage.clickSaveButton();
		if(adminEmployeeDocumentsPage.isSuccessMessageDisplayedAfterEmployeeDocumentsAdded()) {
			adminEmployeeDocumentsPage.clickOkButton();
		}
	}

	@Test(priority=2)
	public void employeeOtherDocumentTest() throws Exception{
		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeOtherDocumentsPage=employeeHomePage.clickOnOtherDocumentsTab();
		employeeOtherDocumentsPage.clickExpandableSearchButton();
		Thread.sleep(2000);
		employeeOtherDocumentsPage.enterSearchKeyInSearchBar(documentTitle);
		Thread.sleep(4000);
	   // Assert.assertEquals(employeeOtherDocumentsPage.getEmpDocumentTitleDisplayedOrNot(),documentTitle);
	
	}
	@Test(priority=3)
	public void employeeDocumentInactiveTest() throws Exception{
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminEmployeePage= adminHomePage.clickOnEmployeeTab();
		adminEmployeeDocumentsPage= adminEmployeePage.clickOnEmployeeDocumentsTab();	
		adminEmployeeDocumentsPage.clickExpandableSearchButton();
		adminEmployeeDocumentsPage.enterSearchKeyInSearchBar(prop.getProperty("employeeId").trim());
		adminEmployeeDocumentsPage.clickChangeStatusButton();

		if(adminEmployeeDocumentsPage.isSuccessAlertDisplayedAfterInactive()) {
			adminEmployeeDocumentsPage.clickYesButton();
		}
		if(adminEmployeeDocumentsPage.isSuccessMessageDisplayedAfterInactive()) {
			adminEmployeeDocumentsPage.clickUpdateOkButton();
		}
		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeeOtherDocumentsPage=employeeHomePage.clickOnOtherDocumentsTab();
		employeeOtherDocumentsPage.clickExpandableSearchButton();
		employeeOtherDocumentsPage.enterSearchKeyInSearchBar(documentTitle);
	}
}
