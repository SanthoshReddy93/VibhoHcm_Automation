package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminMaintenancePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addMaintenanceButton=By.xpath("//span[contains(text(),'Add Maintenance')]/parent::a");
	
	//add Maintenance locators
	private By assetNameAndId=By.name("asset_id");
	private By supplier=By.name("supplier_id");
	private By newSupplierTextField=By.xpath("//input[@data-id='Supplier']");
	private By newSupplierTextFieldSaveButton=By.xpath("//button[@onclick='myFormsave();']");
	private By type=By.name("type_id");
	private By newTypeTextField=By.xpath("//input[@data-id='Type']");
	private By newTypeTextFieldSaveButton=By.xpath("//button[@onclick='myFormsave();']");
	private By startDate=By.name("start_dt");
	private By endDate=By.name("end_dt");
	private By comments=By.id("comments");
	private By saveButton=By.xpath("//button[text()=' Save']");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Maintenance Saved  Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");


	//2. Create a page constructor
	public AdminMaintenancePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line	
	}

	//3. Create page actions/Methods
	@Step("...getting Admin Maintenance page url...")
	public String getComponentsPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.ADMIN_MAINTENANCE_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Components Page URL: "+url);
		return url;
	}
	
	@Step("...clicking add Maintenance button ...")
	public void clickAddMaintenanceButton() {
		eleUtil.waitForElementVisible(this.addMaintenanceButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.addMaintenanceButton);
	}
	
	@Step("...selecting asset name and Id ...")
	public void selectAssetNameAndId(String assetNameAndId) {
		eleUtil.waitForElementVisible(this.assetNameAndId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.assetNameAndId, assetNameAndId);
	}
	
	@Step("...selecting asset name and Id by random index ...")
	public String selectAssetNameAndIdByRandomIndex() {
		eleUtil.waitForElementVisible(this.assetNameAndId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.assetNameAndId);
	}
	
	@Step("...selecting maintenance supplier ...")
	public void selectSupplier(String supplier) {
		eleUtil.waitForElementVisible(this.supplier, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.supplier, supplier);
	}
	
	@Step("...selecting maintenance supplier by index randomly...")
	public String selectSupplierRandomlyByIndex() {
		eleUtil.waitForElementVisible(this.supplier, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.supplier);
	}
	@Step("...adding new Supplier in maintenance  ...")
	public void addNewSupplier(String newSupplier) {
		eleUtil.waitForElementVisible(this.newSupplierTextField, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.newSupplierTextField, newSupplier);
		eleUtil.doClick(this.newSupplierTextFieldSaveButton);
	}
	
	@Step("...selecting maintenance type ...")
	public void selectType(String type) {
		eleUtil.waitForElementVisible(this.type, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.type, type);
	}
	
	@Step("...selecting maintenance type by index randomly ...")
	public String selectTypeRandomlyByIndex() {
		eleUtil.waitForElementVisible(this.type, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.type);
	}
	
	@Step("...adding new type in maintenance  ...")
	public void addNewType(String newType) {
		eleUtil.waitForElementVisible(this.newTypeTextField, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.newTypeTextField, newType);
		eleUtil.doClick(this.newTypeTextFieldSaveButton);
	}
	
	@Step("...selecting Maintenance Start Date ...")
	public void selectStartDate(String startDate) {
		eleUtil.waitForElementVisible(this.startDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(startDate);
	}
	
	@Step("...selecting Maintenance End Date ...")
	public void selectEndDate(String endDate) {
		eleUtil.waitForElementVisible(this.endDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(endDate);
	}
	
	@Step("...entering Maintenance comments ...")
	public void enterComments(String comments) {
		eleUtil.scrollToViewElement(this.comments);
		eleUtil.waitForElementVisible(this.comments, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.comments, comments);
	}
	
	@Step("...clicking save button while adding maintenance  ...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	
	@Step("...getting success message after maintenence is adding successfully  ...")
	public String getSuccessMessageAfterAddingMaintenance() {
		eleUtil.waitForElementVisible(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the maintenance")
	public boolean isSuccessMessageDisplayedAfterSavingMaintenance() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the maintenance");
			return false;
		}
		
	}
	@Step("...clicking Ok button After adding maintenance  ...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

}
