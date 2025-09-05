package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminEmployeeChecksPageTest extends BaseTest {

	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminEmployeePage= adminHomePage.clickOnEmployeeTab();
		adminEmployeeChecksPage= adminEmployeePage.clickOnEmployeeChecksTab();	
	}
	String employeeNameAndId;
	String employeeCode;
	@Test(priority=1)
	public void addOneEmployeeChecksTest() {
		adminEmployeeChecksPage.clickAddEmployeeCheckButton();
		employeeNameAndId=adminEmployeeChecksPage.selectEmployeeRandomlyByIndexAndGetText();
		adminEmployeeChecksPage.selectITCDocumentTypeCheckbox();
		adminEmployeeChecksPage.choosingITCFileOfEmployee("itc.png");
		adminEmployeeChecksPage.clickSaveButton();
		Assert.assertTrue(adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksAdded());
		if (adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksAdded()) {
			adminEmployeeChecksPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void searchOneEmployeeChecksTest() throws InterruptedException {
		employeeCode=testUtil.gettingEmployeeCodeFromEmployeeName(employeeNameAndId);
		adminEmployeeChecksPage.clickExpandableSearchButton();
		adminEmployeeChecksPage.enterSearchKeyInSearchBar(employeeCode);
		adminEmployeeChecksPage.clickViewAllButton(employeeCode);
		Assert.assertTrue(adminEmployeeChecksPage.isEmployeeChecksAdded( "itc", testUtil.generateCurrentDateWithZeroInDate()));	
	}

	@Test(priority=3)
	public void updatingEmployeeCheckTest() throws InterruptedException {
		adminEmployeeChecksPage.clickDropdownMenuAndEditButton("itc", testUtil.generateCurrentDateWithZeroInDate());
		adminEmployeeChecksPage.clickYesButton();
		adminEmployeeChecksPage.clickUpdateButton();
		Assert.assertTrue(adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksUpdated());
		if(adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksUpdated()) {
			adminEmployeeChecksPage.clickOkButton();
		}
		adminEmployeeChecksPage.clickBackButton();


	}
	//	(//table[@class='table nowrap dataTable no-footer'])[2]/tbody/tr[1]/td[3]
	@Test(priority=4)
	public void addManyEmployeeChecksTest() {
		adminEmployeeChecksPage.clickAddEmployeeCheckButton();
		employeeNameAndId=adminEmployeeChecksPage.selectEmployeeRandomlyByIndexAndGetText();
		adminEmployeeChecksPage.selectITCDocumentTypeCheckbox();
		adminEmployeeChecksPage.selectCriminalDocumentTypeCheckbox();
		adminEmployeeChecksPage.choosingITCFileOfEmployee("itc.png");
		adminEmployeeChecksPage.choosingCriminalFileOfEmployee("criminal.png");
		adminEmployeeChecksPage.clickSaveButton();
		Assert.assertTrue(adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksAdded());
		if (adminEmployeeChecksPage.isSuccessMessageDisplayedAfterEmployeeChecksAdded()) {
			adminEmployeeChecksPage.clickOkButton();
		}
	}
	@Test(priority=5, dependsOnMethods="addManyEmployeeChecksTest")
	public void searchManyEmployeeChecksTest() throws InterruptedException {
		employeeCode=testUtil.gettingEmployeeCodeFromEmployeeName(employeeNameAndId);
		adminEmployeeChecksPage.clickExpandableSearchButton();
		adminEmployeeChecksPage.enterSearchKeyInSearchBar(employeeCode);
		adminEmployeeChecksPage.clickViewAllButton(employeeCode);
		Assert.assertTrue(adminEmployeeChecksPage.isEmployeeChecksAdded( "itc", testUtil.generateCurrentDateWithZeroInDate()));	
		Assert.assertTrue(adminEmployeeChecksPage.isEmployeeChecksAdded( "criminal", testUtil.generateCurrentDateWithZeroInDate()));	

	}


}
