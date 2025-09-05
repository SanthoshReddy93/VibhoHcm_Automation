package vibho.qa.vibhohcm.tests;

import java.util.NoSuchElementException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminClaimTypesPageTest extends BaseTest {

	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminConfigurationMenuPage= adminHomePage.clickOnConfigurationMenuTab();
		adminClaimTypesPage= adminConfigurationMenuPage.clickOnClaimTypes();
	}
	String randomText=testUtil.generateRandomText(4);
	String claimTypeName="Automation "+randomText+" Claim";


	@Test(priority=1)
	public void addClaimTypeTest() {
		adminClaimTypesPage.clickAddClaimTypeButton();
		adminClaimTypesPage.enterClaimTypeName(claimTypeName);
		adminClaimTypesPage.enterClaimTypeShortCode(randomText.toUpperCase());
		adminClaimTypesPage.clickSaveButton();
		if(adminClaimTypesPage.isSuccessMessageDisplayedAfterSaving()) {
			adminClaimTypesPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameClaimTypeTest() {
		adminClaimTypesPage.clickAddClaimTypeButton();
		adminClaimTypesPage.enterClaimTypeName(claimTypeName);
		adminClaimTypesPage.enterClaimTypeShortCode(randomText.toUpperCase());
		adminClaimTypesPage.clickSaveButton();
		if(adminClaimTypesPage.isErrorMessageAlreadyClaimTypeExistDisplayed()) {
			adminClaimTypesPage.clickOkButton();
		}
	}

	@Test(priority=3)
	public void addingClaimTypeShortCodeTest() {
		adminClaimTypesPage.clickAddClaimTypeButton();
		adminClaimTypesPage.enterClaimTypeName("new"+claimTypeName);
		adminClaimTypesPage.enterClaimTypeShortCode(randomText.toUpperCase());
		adminClaimTypesPage.clickSaveButton();

		if(adminClaimTypesPage.isErrorMessageAlreadyClaimTypeShortCodeDExistDisplayed()) {
			adminClaimTypesPage.clickOkButton();
		}
	}
	@Test(priority=4)
	public void searchingAddedClaimTypeTest() {
		adminClaimTypesPage.clickExpandableSearchButton();
		adminClaimTypesPage.enterSearchKeyInSearchBar(claimTypeName);
		Assert.assertEquals(adminClaimTypesPage.getTextOfTheSeachedClaimType(claimTypeName), claimTypeName);
	}
	@Test(priority=5)
	public void updatingAddedClaimTypeTest() {
		adminClaimTypesPage.clickEditButton(claimTypeName);
		adminClaimTypesPage.enterClaimTypeName("new "+claimTypeName);
		adminClaimTypesPage.clickUpdateButton();
		if(adminClaimTypesPage.isSuccessMessageDisplayedAfterUpdating()) {
			adminClaimTypesPage.clickOkButton();
		}
	}
	@Test(priority=6)
	public void searchingUpdatedClaimTypeTest() {

		adminClaimTypesPage.clickExpandableSearchButton();
		adminClaimTypesPage.enterSearchKeyInSearchBar(claimTypeName);
		Assert.assertEquals(adminClaimTypesPage.getTextOfTheSeachedClaimType("new "+claimTypeName), "new "+claimTypeName);


	}

}
