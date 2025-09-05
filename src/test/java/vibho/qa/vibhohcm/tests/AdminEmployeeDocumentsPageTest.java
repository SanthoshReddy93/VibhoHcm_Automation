package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminEmployeeDocumentsPageTest extends BaseTest{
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
	public void addEmployeeDocumentTest() {
		adminEmployeeDocumentsPage.clickAddDocumentButton();
		adminEmployeeDocumentsPage.enterDocumentTitle(documentTitle);
		employeeNameAndId= adminEmployeeDocumentsPage.selectEmployeeRandomlyByIndexAndGetText();
		employeeCode=testUtil.gettingEmployeeCodeFromEmployeeName(employeeNameAndId);
		template=adminEmployeeDocumentsPage.selectTemplateRandomlyByIndexAndGetText();
		adminEmployeeDocumentsPage.clickSaveButton();
		if(adminEmployeeDocumentsPage.isSuccessMessageDisplayedAfterEmployeeDocumentsAdded()) {
			adminEmployeeDocumentsPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void searchAddedEmployeeDocumentTest() {
		adminEmployeeDocumentsPage.clickExpandableSearchButton();
		adminEmployeeDocumentsPage.enterSearchKeyInSearchBar(employeeNameAndId);
		Assert.assertTrue(adminEmployeeDocumentsPage.isEmployeeDocumentDisplayedAfterSearching(documentTitle, employeeCode));
	}
	@Test(priority=3)
	public void updateEmployeeDocumentTest() {
		adminEmployeeDocumentsPage.clickDropdownButton(documentTitle, employeeCode);
		adminEmployeeDocumentsPage.clickEditButton(documentTitle, employeeCode);
		adminEmployeeDocumentsPage.enterDocumentTitle("new"+documentTitle);
		adminEmployeeDocumentsPage.clickUpdateButton();
		if(adminEmployeeDocumentsPage.isSuccessMessageDisplayedAfterEmployeeDocumentsUpdated()) {
			adminEmployeeDocumentsPage.clickOkButton();
		}
	}

}
