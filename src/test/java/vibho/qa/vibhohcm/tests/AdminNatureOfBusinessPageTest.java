package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminNatureOfBusinessPageTest  extends BaseTest {
	
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminPurchaseOrdersPage= adminHomePage.clickOnPurchaseOrdersTab();
		adminNatureOfBussinessPage= adminPurchaseOrdersPage.clickOnNatureOfBussinessTab();
	}
    
    String natureOfBusinessName="Auto "+testUtil.generateRandomText(6)+" NOB";
	
	@Test(priority=1)
	public void addNatureOfBusinessTest() {
		adminNatureOfBussinessPage.clickAddNatureOfBusinessButton();
		adminNatureOfBussinessPage.enterNatureOfBusinessName(natureOfBusinessName);
		adminNatureOfBussinessPage.clickSaveButton();
		Assert.assertTrue(adminNatureOfBussinessPage.isSuccessMessageDisplayedAfterSaving());
		if(adminNatureOfBussinessPage.isSuccessMessageDisplayedAfterSaving()) {
		adminNatureOfBussinessPage.clickOkButton();
		}
	}
	@Test(priority=2)
	public void addingSameNatureOfBusinessTest() {
		adminNatureOfBussinessPage.clickAddNatureOfBusinessButton();
		adminNatureOfBussinessPage.enterNatureOfBusinessName(natureOfBusinessName);
		adminNatureOfBussinessPage.clickSaveButton();
		Assert.assertTrue(adminNatureOfBussinessPage.isErrorMessageAlreadyExistDisplayedAfterSavingSameNatureOfBusiness());
		if(adminNatureOfBussinessPage.isErrorMessageAlreadyExistDisplayedAfterSavingSameNatureOfBusiness()) {
		adminNatureOfBussinessPage.clickOkButton();
		}
	}
	@Test(priority=3)
	public void searchingAddedNatureOfBusinessTest() {
		adminNatureOfBussinessPage.clickExpandableSearchButton();
		adminNatureOfBussinessPage.enterSearchKeyInSearchBar(natureOfBusinessName);
		Assert.assertEquals(adminNatureOfBussinessPage.getTextOfTheSeachedNatureOfBusiness(natureOfBusinessName), natureOfBusinessName);
	}
	@Test(priority=4)
	public void updatingSearchedNatureOfBusinessTest() {
		adminNatureOfBussinessPage.clickDropdownButton(natureOfBusinessName);
		adminNatureOfBussinessPage.clickEditButton(natureOfBusinessName);
		adminNatureOfBussinessPage.enterNatureOfBusinessName("new "+natureOfBusinessName);
		adminNatureOfBussinessPage.clickUpdateButton();
		Assert.assertTrue(adminNatureOfBussinessPage.isSuccessMessageDisplayedAfterUpdating());
		if(adminNatureOfBussinessPage.isSuccessMessageDisplayedAfterUpdating()) {
			adminNatureOfBussinessPage.clickOkButton();
		}
	}
	@Test(priority=5)
	public void searchingAfterUpdatingNatureOfBusinessTest() {
		adminNatureOfBussinessPage.clickExpandableSearchButton();
		adminNatureOfBussinessPage.enterSearchKeyInSearchBar(natureOfBusinessName);
		Assert.assertEquals(adminNatureOfBussinessPage.getTextOfTheSeachedNatureOfBusiness("new "+natureOfBusinessName), "new "+natureOfBusinessName);
	}
	

}
