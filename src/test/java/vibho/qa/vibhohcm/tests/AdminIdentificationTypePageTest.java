package vibho.qa.vibhohcm.tests;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminIdentificationTypePageTest extends BaseTest{
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminIdentificationTypePage= adminConfigurationMenuPage.clickOnIdentificationTypeTab();
	}
    
    String identificationTypeName="Automation " +testUtil.generateRandomText(10)+" Identification Type";
	
	@Test(priority=1)
	public void addIdentificationTypeTest() {
		adminIdentificationTypePage.clickAddIdentificationTypeButton();
		adminIdentificationTypePage.enterIdentificationTypeName(identificationTypeName);
		adminIdentificationTypePage.clickSaveButton();
		Assert.assertTrue(adminIdentificationTypePage.isSuccessMessageDisplayedAfterSaving());
		if(adminIdentificationTypePage.isSuccessMessageDisplayedAfterSaving()) {
		adminIdentificationTypePage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameIdentificationTypeTest() {
		adminIdentificationTypePage.clickAddIdentificationTypeButton();
		adminIdentificationTypePage.enterIdentificationTypeName(identificationTypeName);
		adminIdentificationTypePage.clickSaveButton();
		Assert.assertTrue(adminIdentificationTypePage.isErrorMessageAlreadyExistDisplayed());
		if(adminIdentificationTypePage.isErrorMessageAlreadyExistDisplayed()) {
		adminIdentificationTypePage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedIdentificationTypeTest() {
		adminIdentificationTypePage.clickExpandableSearchButton();
		adminIdentificationTypePage.enterSearchKeyInSearchBar(identificationTypeName);
		Assert.assertEquals(adminIdentificationTypePage.getTextOfTheSeachedIdentificationType(identificationTypeName), identificationTypeName);
	}
	@Test(priority=4)
	public void updatingTheSeachedIdentificationTypeTest() {
		adminIdentificationTypePage.clickEditButton(identificationTypeName);
		adminIdentificationTypePage.enterIdentificationTypeName("new "+identificationTypeName);
		adminIdentificationTypePage.clickUpdateButton();
		Assert.assertTrue(adminIdentificationTypePage.isSuccessMessageDisplayedAfterUpdating());
		if(adminIdentificationTypePage.isSuccessMessageDisplayedAfterUpdating()) {
		adminIdentificationTypePage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingUpdatedIdentificationTypeTest() {
		adminIdentificationTypePage.clickExpandableSearchButton();
		adminIdentificationTypePage.enterSearchKeyInSearchBar(identificationTypeName);
		Assert.assertEquals(adminIdentificationTypePage.getTextOfTheSeachedIdentificationType("new "+identificationTypeName), "new "+identificationTypeName);
		
		
	}

}
