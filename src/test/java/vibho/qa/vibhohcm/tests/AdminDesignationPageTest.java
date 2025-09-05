package vibho.qa.vibhohcm.tests;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;


public class AdminDesignationPageTest extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminDesignationsPage= adminConfigurationMenuPage.clickOnDesignationsTab();
	}
    
    String designationName="Automation "+testUtil.generateRandomText(10)+" Designation";
	
	@Test(priority=1)
	public void addDesignationTest() {
		adminDesignationsPage.clickAddDesignationButton();
		adminDesignationsPage.enterDesignationName(designationName);
		adminDesignationsPage.clickSaveButton();
		Assert.assertTrue(adminDesignationsPage.isSuccessMessageDisplayedAfterSaving());
		if(adminDesignationsPage.isSuccessMessageDisplayedAfterSaving()) {
		adminDesignationsPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameDesignationTest() {
		adminDesignationsPage.clickAddDesignationButton();
		adminDesignationsPage.enterDesignationName(designationName);
		adminDesignationsPage.clickSaveButton();
		Assert.assertTrue(adminDesignationsPage.isErrorMessageAlreadyExistDisplayedAfterSavingSameDesignation());
		if(adminDesignationsPage.isErrorMessageAlreadyExistDisplayedAfterSavingSameDesignation()) {
		adminDesignationsPage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedDesignationTest() {
		adminDesignationsPage.clickExpandableSearchButton();
		adminDesignationsPage.enterSearchKeyInSearchBar(designationName);
		Assert.assertEquals(adminDesignationsPage.getTextOfTheSeachedDesignation(designationName), designationName);
	}
	@Test(priority=4)
	public void updatingSearchedDesignationTest() {
		adminDesignationsPage.clickEditButton(designationName);
		adminDesignationsPage.enterDesignationName("new "+designationName);
		adminDesignationsPage.clickUpdateButton();
		Assert.assertTrue(adminDesignationsPage.isSuccessMessageDisplayedAfterUpdating());
		if(adminDesignationsPage.isSuccessMessageDisplayedAfterUpdating()) {
			adminDesignationsPage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingAfterUpdatingDesignationTest() {
		adminDesignationsPage.clickExpandableSearchButton();
		adminDesignationsPage.enterSearchKeyInSearchBar(designationName);
		Assert.assertEquals(adminDesignationsPage.getTextOfTheSeachedDesignation("new "+designationName), "new "+designationName);
	}
	

}
