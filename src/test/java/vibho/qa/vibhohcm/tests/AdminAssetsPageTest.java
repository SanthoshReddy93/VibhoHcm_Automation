package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.utils.ExcelUtil;

public class AdminAssetsPageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminAssetsPage=adminHomePage.clickAssetTab();
	}

	//	@DataProvider
	//	public Object[][] getAssetsTestData(){
	//		Object employeeData[][]=ExcelUtil.getTestData("assets");
	//		return employeeData;
	//	}  , dataProvider = "getAssetsTestData"
	String assetName="Auto Asset"+testUtil.generateRandomNumberAsString(4);
	String supplier="Auto "+testUtil.generateRandomText(3)+" Supplier";
	String location="Auto "+testUtil.generateRandomText(3)+" Location";
	String brand="Auto "+testUtil.generateRandomText(3)+" Brand";
	String assetType="Auto "+testUtil.generateRandomText(3)+" Asset Type";
	static String assetTag;
	@Test(priority=1)
	public void addingAssetTest(){
		adminAssetsPage.clickAddAssetButton();
		adminAssetsPage.enterAssetName(assetName);
		assetTag=adminAssetsPage.getAssetTag();
		System.out.println("assetTag:"+assetTag);
		adminAssetsPage.addNewSupplier(supplier);
		adminAssetsPage.selectSupplier(supplier);
		adminAssetsPage.addNewLocation(location);
		adminAssetsPage.selectLocation(location);
		adminAssetsPage.addNewBrand(brand);
		adminAssetsPage.selectBrand(brand);
		adminAssetsPage.enterSerialNumber(testUtil.generateRandomNumberAsString(10));
		adminAssetsPage.addNewAssetType(assetType);
		adminAssetsPage.selectAssetType(assetType);
		adminAssetsPage.enterCost(testUtil.generateRandomNumberAsString(5));
		adminAssetsPage.selectPurchaseDate("23-Jan-2024");
		adminAssetsPage.selectWarranty("24-Jan-2025");
		adminAssetsPage.selectAssetStatus("Active");
		adminAssetsPage.choosingAssetPhoto("hemanth sign.png");
		adminAssetsPage.enterDescription("Automation purpose description");
		adminAssetsPage.clickSaveButton();
		if(adminAssetsPage.isSuccessMessageDisplayedAfterAddingAsset()) {
			adminAssetsPage.clickOkButton();
		}
	}

	@Test(priority=2,dependsOnMethods = "addingAssetTest")
	public void searchingAssetTest() throws InterruptedException{
		adminAssetsPage.clickExpandableSearchButton();
		adminAssetsPage.enterSearchKeyInSearchBar(assetTag);
		Assert.assertTrue(adminAssetsPage.isAssetTagDisplayedAfterSearching(assetTag)); 
	}
	
	@Test(priority=3,dependsOnMethods = "addingAssetTest")
	public void updatingAssetTest() throws InterruptedException{
		adminAssetsPage.clickDropdownMenuButton();
		adminAssetsPage.clickEditButtonInDropdownMenu();
		adminAssetsPage.enterAssetName("New "+assetName);
		adminAssetsPage.enterSerialNumber(testUtil.generateRandomNumberAsString(10)+1);
		adminAssetsPage.enterCost(testUtil.generateRandomNumberAsString(5)+1);
		adminAssetsPage.selectPurchaseDate("24-Jan-2024");
		adminAssetsPage.selectWarranty("2-Feb-2025");
		adminAssetsPage.selectAssetStatus("Active");
		adminAssetsPage.choosingAssetPhoto("hemanth sign.png");
		adminAssetsPage.enterDescription("New Automation purpose description");
		adminAssetsPage.clickUpdateButton();
		if(adminAssetsPage.isSuccessMessageDisplayedAfterUpdatingAsset()) {
			adminAssetsPage.clickOkButton();
		}
	}
	
	@Test(priority=4)
	public void requiredFieldsErrorMessageTest() {
		adminAssetsPage.clickAddAssetButton();
		adminAssetsPage.clickSaveButton();
		softAssert.assertTrue(adminAssetsPage.checkAssetNameRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkSupplierRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkLocationRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkBrandRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkSerialNumberRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkAssetTypeRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkCostRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkPurchaseDateRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkWarrantyRequiredErrorMessage());
		softAssert.assertTrue(adminAssetsPage.checkStatusRequiredErrorMessage());
		
	}



}
