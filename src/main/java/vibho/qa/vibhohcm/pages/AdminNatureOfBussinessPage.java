package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminNatureOfBussinessPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	
	//add nature of bussiness
	private By addNatureOfBusinessButton=By.xpath("//span[text()=' Add Nature of Business']");
	private By natureOfBusiness=By.name("name");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By cancelButton=By.xpath("//a[text()='Cancel']");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");
	
	private By successMessage=By.xpath("//h2[text()='Nature of Business Saved Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");
	
	private By updateButton=By.xpath("//button[text()='Update']");
	
	private By updateSuccessMessage=By.xpath("//h2[text()='Nature of Business Updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Nature of Business Already Existed!...']");


	//2. Create a page constructor
	public AdminNatureOfBussinessPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementVisible(searchBar, AppConstants.DEFAULT_LONG_TIME_OUT ).sendKeys(searchKey);
	}

	@Step("...checking admin nature of business page url...")
	public boolean getAdminEmployeeChecksURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_NATURE_OF_BUSSINESS_PAGE_URL_FRACTION_VALUE);
	}
	//
	@Step("...clicking add nature of business button...")
	public void clickAddNatureOfBusinessButton() {
		eleUtil.waitForElementPresence(this.addNatureOfBusinessButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	
	
	@Step("...entering nature of business...")
	public void enterNatureOfBusinessName(String natureOfBusiness) {
		eleUtil.waitForElementPresence(this.natureOfBusiness, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.natureOfBusiness, natureOfBusiness);
	}
	
	@Step("...clicking Save Button in nature of business...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	
	@Step("...clicking Back Button in nature of business...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the nature of business")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}
	
	@Step("... checking success message displayed after saving the nature of business")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the nature of business");
			return false;
		}
		
	}
	
	@Step("...clicking Ok Button in nature of business...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	@Step("... getting error message already exist nature of business")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}

	@Step("... checking error message already exist displayed after saving the same nature of business")
	public boolean isErrorMessageAlreadyExistDisplayedAfterSavingSameNatureOfBusiness() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message already exist not displayed after saving the same nature of business");
			return false;
		}
		
	}
	
	
	@Step("... getting text of the searched nature of business")
	public String getTextOfTheSeachedNatureOfBusiness(String natureOfBusiness) {
		eleUtil.waitForElementPresence(By.xpath("//td[text()='"+natureOfBusiness+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//td[text()='"+natureOfBusiness+"']"));
	}
	//td[text()='banking']/following-sibling::td/following-sibling::td/div/div/button
	
	@Step("...clicking drop down button corresponding to the nature of business...")
	public void clickDropdownButton(String natureOfBusiness) {
		By locator=By.xpath("//td[text()='"+natureOfBusiness+"']/following-sibling::td/following-sibling::td/div/div/button");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		
	}
	
	//td[text()='banking']/following-sibling::td/following-sibling::td/div/div/button/following-sibling::div/a
	@Step("...clicking Edit button corresponding to the nature of business...")
	public void clickEditButton(String natureOfBusiness) {
		By locator=By.xpath("//td[text()='"+natureOfBusiness+"']/following-sibling::td/following-sibling::td/div/div/button/following-sibling::div/a");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		
	}
	
	@Step("...clicking Update Button in nature of business...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}
	
	
	@Step("... getting success message after updating the nature of business")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.updateSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.updateSuccessMessage);
	}
	
	@Step("... checking success message displayed after updating the nature of business")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.updateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after upating the nature of business");
			return false;
		}
	}

}
