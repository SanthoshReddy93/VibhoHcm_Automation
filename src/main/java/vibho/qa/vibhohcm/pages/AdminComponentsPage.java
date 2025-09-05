package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminComponentsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addComponentButton=By.xpath("//span[contains(text(),'Add Component')]/parent::a");


	//add component locators
	private By assetNameAndId=By.name("asset_id");
	private By componentName=By.name("name");
	private By serialNumber=By.name("serial_no");
	private By quantity=By.name("qty");
	private By supplier=By.name("supplier_id");
	private By assetType=By.name("asset_type_id");
	private By location=By.name("location_id");
	private By brand=By.name("brand_id");
	private By cost=By.name("cost");
	private By purchaseDate=By.name("purchase_date");
	private By warranty=By.name("warranty");
	private By status=By.name("status_id");
	private By componentPhoto=By.id("simage");
	private By description=By.id("description");

	private By saveButton=By.xpath("//button[text()=' Save']");

	private By successMessage=By.xpath("//h2[text()='Component Saved  Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");


	//2. Create a page constructor
	public AdminComponentsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line	
	}

	//3. Create page actions/Methods
	@Step("...getting Admin Components page url...")
	public String getComponentsPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.ADMIN_COMPONENTS_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Assets Page URL: "+url);
		return url;
	}

	//Components method
	@Step("...clicking add component button ...")
	public void clickAddComponentButton() {
		eleUtil.waitForElementVisible(this.addComponentButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.addComponentButton);
	}
	
	@Step("...selecting asset name and Id ...")
	public void selectAssetNameAndId(String assetNameAndId) {
		eleUtil.waitForElementVisible(this.assetNameAndId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.assetNameAndId, assetNameAndId);
	}
	
	@Step("...selecting asset name and Id ...")
	public void selectAssetNameAndIdByIndex(int index) {
		eleUtil.waitForElementVisible(this.assetNameAndId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.assetNameAndId, index);
	}
	
	@Step("...entering component name ...")
	public void enterComponentName(String componentName) {
		eleUtil.waitForElementVisible(this.componentName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.componentName, componentName);
	}
	
	@Step("...entering serial number ...")
	public void enterSerialNumber(String serialNumber) {
		eleUtil.waitForElementVisible(this.serialNumber, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.serialNumber, serialNumber);
	}
	
	@Step("...entering quantity ...")
	public void enterQuatity(String quantity) {
		eleUtil.waitForElementVisible(this.quantity, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.quantity, quantity);
	}
	
	@Step("...selecting component supplier ...")
	public void selectSupplier(String supplier) {
		eleUtil.waitForElementVisible(this.supplier, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.supplier, supplier);
	}
	
	@Step("...selecting component supplier by index ...")
	public void selectSupplierByIndex(int index) {
		eleUtil.waitForElementVisible(this.supplier, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.supplier, index);
	}
	
	@Step("...selecting Asset type ...")
	public void selectAssetType(String assetType) {
		eleUtil.waitForElementVisible(this.assetType, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.assetType, assetType);
	}
	
	@Step("...selecting Asset type by index ...")
	public void selectAssetTypeByIndex(int index) {
		eleUtil.waitForElementVisible(this.assetType, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.assetType, index);
	}
	
	@Step("...selecting location ...")
	public void selectLocation(String location) {
		eleUtil.waitForElementVisible(this.location, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.location, location);
	}
	
	@Step("...selecting location by index ...")
	public void selectLocationByIndex(int index) {
		eleUtil.waitForElementVisible(this.location, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.location, index);
	}
	
	@Step("...selecting brand ...")
	public void selectBrand(String brand) {
		eleUtil.waitForElementVisible(this.brand, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.brand, brand);
	}
	
	@Step("...selecting brand by index ...")
	public void selectBrandByIndex(int index) {
		eleUtil.waitForElementVisible(this.brand, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.brand, index);
	}
	
	@Step("...entering component cost ...")
	public void enterCost(String cost) {
		eleUtil.waitForElementVisible(this.cost, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.cost, cost);
	}
	
	@Step("...selecting component Purchase Date ...")
	public void selectPurchaseDate(String purchaseDate) {
		eleUtil.waitForElementVisible(this.purchaseDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectUiDatePickerCalenderDate(this.purchaseDate,purchaseDate);
	}
	
	@Step("...selecting component Warranty Date ...")
	public void selectWarranty(String warranty) {
		eleUtil.waitForElementVisible(this.warranty, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectUiDatePickerCalenderDate(this.warranty,warranty);
	}
	
	@Step("...selecting component Status ...")
	public void selectComponentStatus(String componentStatus) {
		eleUtil.scrollToViewElement(this.status);
		eleUtil.waitForElementVisible(this.status, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.status, componentStatus);
	}
	
	@Step("...choosing Asset Photo...")
	public void choosingComponentPhoto(String fileName){
		eleUtil.scrollToViewElement(this.componentPhoto);
		eleUtil.waitForElementPresence(this.componentPhoto, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/component photos/"+fileName);
	}
	
	@Step("...entering component description ...")
	public void enterDescription(String description) {
		eleUtil.scrollToViewElement(this.description);
		eleUtil.waitForElementVisible(this.description, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.description, description);
	}
	
	@Step("...clicking save button while adding component  ...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	
	@Step("...getting success message after asset is adding successfully  ...")
	public String getSuccessMessageAfterAddingComponent() {
		eleUtil.waitForElementVisible(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}
	
	@Step("...checking success message displayed after asset is adding successfully  ...")
	public boolean isSuccessMessageDisplayedAfterAddingComponent() {
		try {
		return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch (NoSuchElementException e) {
			System.out.println("success message not displayed after adding component");
			return false;
		}
	}
	
	@Step("...clicking Ok button After adding component  ...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	

}
