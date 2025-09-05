package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminComponentsPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminAssetsPage=adminHomePage.clickAssetTab();
		adminComponentsPage=adminAssetsPage.clickComponentsTab();
	}
	@Test(priority=1)
	public void addingComponentTest(){
		adminComponentsPage.clickAddComponentButton();
		adminComponentsPage.selectAssetNameAndIdByIndex(1);
		adminComponentsPage.enterComponentName("Automation Component Name");
		adminComponentsPage.enterSerialNumber("Automation Serial Number");
		adminComponentsPage.enterQuatity("2");
		adminComponentsPage.selectSupplierByIndex(1);
		adminComponentsPage.selectAssetTypeByIndex(1);
		adminComponentsPage.selectLocationByIndex(1);
		adminComponentsPage.selectBrandByIndex(1);
		adminComponentsPage.enterCost("1000");
		adminComponentsPage.selectPurchaseDate("1-January-2024");
		adminComponentsPage.selectWarranty("23-February-2025");
		adminComponentsPage.selectComponentStatus("Active");
		adminComponentsPage.choosingComponentPhoto("hemanth sign.png");
		adminComponentsPage.enterDescription("Automation component description");
		adminComponentsPage.clickSaveButton();
		Assert.assertTrue( adminComponentsPage.isSuccessMessageDisplayedAfterAddingComponent());
		if(adminComponentsPage.isSuccessMessageDisplayedAfterAddingComponent()) {
		adminComponentsPage.clickOkButton();
		}
	}
	

}
