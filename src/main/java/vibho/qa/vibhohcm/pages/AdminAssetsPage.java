package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminAssetsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By assetsTab=By.xpath("//a[contains(text(),'Assets')]");
	private By componentsTab=By.xpath("//a[contains(text(),'Components')]");
	private By maintenanceTab=By.xpath("//a[contains(text(),'Maintenance')]");



	//Assets Page Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name=\"search\"]");
	private By dropDownMenuButton=By.xpath("//button[@id='dropdownMenuButton' and @class='hcm-dropdown-button hcm-table-actions-db']");
	private By editButton=By.xpath("//a[text()='Edit']");

	private By addAssetButton=By.xpath("//span[contains(text(),'Add Asset')]/parent::a");
	private By assetName=By.name("name");
	private By assetTag=By.name("asset_tag");

	private By supplier=By.name("supplier_id");
	private By addSupplier=By.xpath("//input[@data-id='Supplier']");
	private By addSupplierSaveButton=By.xpath("//button[@onclick='myFormsave();']");

	private By location=By.name("location_id");
	private By addLocation=By.xpath("//input[@data-id='Location']");
	private By addLocationSaveButton=By.xpath("//button[@onclick='myFormsave();']");

	private By brand=By.name("brand_id");
	private By addBrand=By.xpath("//input[@data-id='Brand']");
	private By addBrandSaveButton=By.xpath("//button[@onclick='myFormsave();']");

	private By serialNumber=By.name("serial_no");
	private By assetType=By.name("asset_type_id");
	private By addAssetType=By.xpath("//input[@data-id='Asset Type']");
	private By addAssetTypeSaveButton=By.xpath("//button[@onclick='myFormsave();']");

	private By cost=By.name("cost");
	private By purchaseDate=By.name("purchase_date");
	private By warranty=By.name("warranty");
	private By status=By.name("status_id");
	private By assetPhoto=By.id("simage");
	private By description=By.id("description");

	private By saveButton=By.xpath("//button[text()='Save']");
	private By updateButton=By.xpath("//button[text()='Update']");

	private By savedSuccessMessage=By.xpath("//h2[text()='Asset Saved Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");
	private By updatedSuccessMessage=By.xpath("//h2[text()='Asset Updated Successfully...']");

	//required fields locators
	private By assetNameRequiredErrorMessage=By.xpath("//input[@id='name']/following-sibling::ul/li[text()='This value is required.']");
	private By supplierRequriedErrorMessage=By.xpath("//select[@id='supplier_id']/following-sibling::ul/li[text()='This value is required.']");
	private By locationRequiredErrorMessage=By.xpath("//select[@id='location_id']/following-sibling::ul/li[text()='This value is required.']");
	private By brandRequiredErrorMessage=By.xpath("//select[@id='brand_id']/following-sibling::ul/li[text()='This value is required.']");
	private By serialNumberErrorMessage=By.xpath("//input[@id='serial_no']/following-sibling::ul/li[text()='This value is required.']");
	private By assetTypeErrorMessage=By.xpath("//select[@id='asset_type_id']/following-sibling::ul/li[text()='This value is required.']");
	private By costErrorMessage=By.xpath("//input[@id='cost']/following-sibling::ul/li[text()='This value is required.']");
	private By purchaseDateErrorMessage=By.xpath("//input[@id='purchase_date']/following-sibling::ul/li[text()='This value is required.']");
	private By warrantyErrorMessage=By.xpath("//input[@id='warranty']/following-sibling::ul/li[text()='This value is required.']");
	private By statusErrorMessage=By.xpath("//select[@id='status_id']/following-sibling::ul/li[text()='This value is required.']");


	//2. Create a page constructor
	public AdminAssetsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line	
	}
	//3. Create page actions/Methods
	@Step("...getting Admin Assets page url...")
	public String getAssetsPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.ADMIN_ASSETS_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Assets Page URL: "+url);
		return url;
	}

	@Step("...clicking on Components Tab in Assets page...")
	public AdminComponentsPage clickComponentsTab() {
		eleUtil.waitForElementPresence(this.componentsTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminComponentsPage(driver);
	}

	@Step("...clicking on Maintenance Tab in Assets page...")
	public AdminMaintenancePage clickMaintenanceTab() {
		eleUtil.waitForElementPresence(this.maintenanceTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminMaintenancePage(driver);
	}

	//Assets methods


	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		WebElement searchInput=driver.findElement(By.xpath("//input[@name=\"search\"]"));
		searchInput.sendKeys(searchKey);
		searchInput=driver.findElement(By.xpath("//input[@name=\"search\"]"));
	}


	@Step("... checking the asset tag after searching from the table")
	public boolean isAssetTagDisplayedAfterSearching(String assetTag) throws InterruptedException {
		Thread.sleep(10000);
		try {
		return eleUtil.getElement(By.xpath("//tbody/tr/td[text()='"+assetTag+"']")).isDisplayed();
		}
		catch (StaleElementReferenceException e) {
			return eleUtil.getElement(By.xpath("//tbody/tr/td[text()='"+assetTag+"']")).isDisplayed();
		}

	}
	@Step("...clicking dropdown menu button...") 
	public void clickDropdownMenuButton() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, dropDownMenuButton);
		eleUtil.clickWhenReady(AppConstants.DEFAULT_LONG_TIME_OUT,dropDownMenuButton);	
	}

	@Step("...clicking dropdown menu after searching button...") 
	public void clickDropdownMenuButtonAfterSearching(String searchKey,String emailId) throws InterruptedException {
		WebElement searchInput=driver.findElement(By.xpath("//input[@name=\"search\"]"));
		searchInput.sendKeys(searchKey);
		searchInput=driver.findElement(By.xpath("//input[@name=\"search\"]"));
		Thread.sleep(3000);
		WebElement searchEmailId=driver.findElement(By.xpath("//tbody/tr/td[text()='"+emailId+"']"));
		String outputEmailId=searchEmailId.getText();
		System.out.println(outputEmailId);
		searchEmailId=driver.findElement(By.xpath("//tbody/tr/td[text()='"+emailId+"']"));
		WebElement dropdown=driver.findElement(dropDownMenuButton);
		dropdown.click();
	}
	@Step("...clicking edit button in dropdown menu...")
	public void clickEditButtonInDropdownMenu() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, editButton);
		eleUtil.doActionsClick(editButton);
	}


	@Step("...clicking add asset button ...")
	public void clickAddAssetButton() {
		eleUtil.waitForElementVisible(this.addAssetButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.addAssetButton);
	}


	@Step("...entering asset name ...")
	public void enterAssetName(String assetName) {
		eleUtil.waitForElementVisible(this.assetName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.assetName, assetName);
	}

	@Step("...getting Asset tag ...")
	public String getAssetTag() {
		return eleUtil.getElementAttribute(this.assetTag, "value");

	}

	@Step("...Adding new asset supplier ...")
	public void addNewSupplier(String supplier) {
		eleUtil.doSelectDropDownByVisibleText(this.supplier, "Other");
		eleUtil.doSendKeys(this.addSupplier, supplier);
		eleUtil.doClick(this.addSupplierSaveButton);
	}

	@Step("...selecting asset supplier ...")
	public void selectSupplier(String supplier) {
		eleUtil.waitForElementVisible(this.supplier, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.supplier, supplier);
	}
	
	@Step("...selecting random asset supplier by index ...")
	public String selectSupplierByRandomIndexAndGettingSelectedValue() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.supplier);
	}

	@Step("...Adding new location ...")
	public void addNewLocation(String location) {
		eleUtil.doSelectDropDownByVisibleText(this.location, "Other");
		eleUtil.doSendKeys(this.addLocation, location);
		eleUtil.doClick(this.addLocationSaveButton);
	}

	@Step("...selecting location ...")
	public void selectLocation(String location) {
		eleUtil.waitForElementVisible(this.location, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.location, location);
	}
	
	@Step("...selecting and getting the value of random location by index ...")
	public String selectLocationByRandomIndexAndGettingSelectedValue() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.location);
	}


	@Step("...Adding new brand ...")
	public void addNewBrand(String brand) {
		eleUtil.doSelectDropDownByVisibleText(this.brand, "Other");
		eleUtil.doSendKeys(this.addBrand, brand);
		eleUtil.doClick(this.addBrandSaveButton);
	}

	@Step("...selecting brand ...")
	public void selectBrand(String brand) {
		eleUtil.waitForElementVisible(this.brand, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.brand, brand);
	}
	@Step("...selecting and getting the value of random brand by index ...")
	public String selectBrandByRandomIndexAndGettingSelectedValue() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.brand);
	}


	@Step("...entering serial number ...")
	public void enterSerialNumber(String serialNumber) {
		eleUtil.waitForElementVisible(this.serialNumber, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.serialNumber, serialNumber);
	}

	@Step("...Adding new asset type ...")
	public void addNewAssetType(String assetType) {
		eleUtil.doSelectDropDownByVisibleText(this.assetType, "Other");
		eleUtil.doSendKeys(this.addAssetType, assetType);
		eleUtil.doClick(this.addAssetTypeSaveButton);
	}

	@Step("...selecting Asset type ...")
	public void selectAssetType(String assetType) {
		eleUtil.waitForElementVisible(this.assetType, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.assetType, assetType);
	}

	@Step("...entering asset cost ...")
	public void enterCost(String cost) {
		eleUtil.waitForElementVisible(this.cost, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.cost, cost);
	}

	@Step("...selecting Asset Purchase Date ...")
	public void selectPurchaseDate(String purchaseDate) {
		eleUtil.waitForElementVisible(this.purchaseDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(purchaseDate);
	}

	@Step("...selecting Asset Warranty Date ...")
	public void selectWarranty(String warranty) {
		eleUtil.waitForElementVisible(this.warranty, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(warranty);
	}

	@Step("...selecting Asset Status ...")
	public void selectAssetStatus(String assetStatus) {
		eleUtil.scrollToViewElement(this.status);
		eleUtil.waitForElementVisible(this.status, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.status, assetStatus);
	}

	@Step("...choosing Asset Photo...")
	public void choosingAssetPhoto(String fileName){
		eleUtil.scrollToViewElement(this.assetPhoto);
		eleUtil.waitForElementPresence(this.assetPhoto, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/asset photos/"+fileName);
	}

	@Step("...entering asset description ...")
	public void enterDescription(String description) {
		eleUtil.scrollToViewElement(this.description);
		eleUtil.waitForElementVisible(this.description, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.description, description);
	}

	@Step("...clicking save button while adding asset  ...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.saveButton);
	}

	@Step("...clicking update button while updating asset  ...")
	public void clickUpdateButton() {
		eleUtil.scrollToViewElement(this.updateButton);
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}

	@Step("...getting success message after asset is adding successfully  ...")
	public String getSuccessMessageAfterAddingAsset() {
		eleUtil.waitForElementVisible(this.savedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.savedSuccessMessage);
	}
	@Step("...checking success message displayed after asset is adding successfully  ...")
	public boolean isSuccessMessageDisplayedAfterAddingAsset() {
		try {
			return eleUtil.getElement(this.savedSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message not displayed after adding asset");
			return false;
		}
	}
	@Step("...clicking Ok button After adding asset  ...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

	@Step("...checking success message displayed after asset is updating successfully  ...")
	public boolean isSuccessMessageDisplayedAfterUpdatingAsset() {
		try {
			return eleUtil.getElement(this.updatedSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message not displayed after updating asset");
			return false;
		}
	}
	
	
	//error message displayed or not methods
	
	
	@Step("...checking asset name required error message...")
	public boolean checkAssetNameRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.assetNameRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking supplier required error message...")
	public boolean checkSupplierRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.supplierRequriedErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking location required error message...")
	public boolean checkLocationRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.locationRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking brand required error message...")
	public boolean checkBrandRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.brandRequiredErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking serial number required error message...")
	public boolean checkSerialNumberRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.serialNumberErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking asset type required error message...")
	public boolean checkAssetTypeRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.assetTypeErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking cost required error message...")
	public boolean checkCostRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.costErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking purchase date required error message...")
	public boolean checkPurchaseDateRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.purchaseDateErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	@Step("...checking warranty required error message...")
	public boolean checkWarrantyRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.warrantyErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking status required error message...")
	public boolean checkStatusRequiredErrorMessage() {
		return eleUtil.waitForElementPresence(this.statusErrorMessage, AppConstants.DEFAULT_SHORT_TIME_OUT).isDisplayed();
	}



}
