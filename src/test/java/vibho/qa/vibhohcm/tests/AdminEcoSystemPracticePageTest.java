package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminEcoSystemPracticePageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPurchaseOrdersPage= adminHomePage.clickOnPurchaseOrdersTab();
		adminEcoSystemPracticePage= adminPurchaseOrdersPage.clickOnEcoSystemPracticeTab();
	}
    
    String ecoSystemPracticeName="Automation "+testUtil.generateRandomText(6)+" ESP";
	
	@Test(priority=1)
	public void addEcoSystemPracticeTest() {
		adminEcoSystemPracticePage.clickAddEcoSystemPracticeButton();
		adminEcoSystemPracticePage.enterEcoSystemPracticeName(ecoSystemPracticeName);
		adminEcoSystemPracticePage.clickSaveButton();
		Assert.assertTrue(adminEcoSystemPracticePage.isSuccessMessageDisplayedAfterSaving());
		if(adminEcoSystemPracticePage.isSuccessMessageDisplayedAfterSaving()) {
		adminEcoSystemPracticePage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameEcoSystemPracticeTest() {
		adminEcoSystemPracticePage.clickAddEcoSystemPracticeButton();
		adminEcoSystemPracticePage.enterEcoSystemPracticeName(ecoSystemPracticeName);
		adminEcoSystemPracticePage.clickSaveButton();
		Assert.assertTrue(adminEcoSystemPracticePage.isErrorMessageAlreadyExistDisplayedAfterSavingSameEcoSystemPractice());
		if(adminEcoSystemPracticePage.isErrorMessageAlreadyExistDisplayedAfterSavingSameEcoSystemPractice()) {
		adminEcoSystemPracticePage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedEcoSystemPracticeTest() {
		adminEcoSystemPracticePage.clickExpandableSearchButton();
		adminEcoSystemPracticePage.enterSearchKeyInSearchBar(ecoSystemPracticeName);
		Assert.assertEquals(adminEcoSystemPracticePage.getTextOfTheSeachedEcoSystemPractice(ecoSystemPracticeName), ecoSystemPracticeName);
	} 
	@Test(priority=4)
	public void updatingSearchedEcoSystemPracticeTest() {
		adminEcoSystemPracticePage.clickDropdownButton(ecoSystemPracticeName);
		adminEcoSystemPracticePage.clickEditButton(ecoSystemPracticeName);
		adminEcoSystemPracticePage.enterEcoSystemPracticeName("new "+ecoSystemPracticeName);
		adminEcoSystemPracticePage.clickUpdateButton();
		Assert.assertTrue(adminEcoSystemPracticePage.isSuccessMessageDisplayedAfterUpdating());
		if(adminEcoSystemPracticePage.isSuccessMessageDisplayedAfterUpdating()) {
			adminEcoSystemPracticePage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingAfterUpdatingEcoSystemPracticeTest() {
		adminEcoSystemPracticePage.clickExpandableSearchButton();
		adminEcoSystemPracticePage.enterSearchKeyInSearchBar(ecoSystemPracticeName);
		Assert.assertEquals(adminEcoSystemPracticePage.getTextOfTheSeachedEcoSystemPractice("new "+ecoSystemPracticeName), "new "+ecoSystemPracticeName);
	}

}
