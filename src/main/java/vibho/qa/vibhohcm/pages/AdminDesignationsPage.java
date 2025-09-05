package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminDesignationsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addDesignationsButton=By.xpath("//span[contains(text(),'Add Designation')]/parent::a");
	//span[contains(text(),'Identification Types')]/parent::a
	
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	
	private By designationName=By.name("designation_name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");
	
	private By successMessageAfterSaving=By.xpath("//h2[text()='Designation saved successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");
	
	private By editButton=By.xpath("//td[contains(text(),'Automation Designation')]/following-sibling::td[2]/descendant::button");
	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Designation Updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Designation already existed!...']");
	
	
	
	//2. Create a page constructor
	public AdminDesignationsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	@Step("...getting admin designations page url...")
	public String getAdminDesignationsPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_DESIGNATIONS_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Designations Page URL: "+url);
		return url;
	}
	
	@Step("...clicking Add Designation button...")
	public void clickAddDesignationButton() {
		eleUtil.waitForElementPresence(this.addDesignationsButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addDesignationsButton);
	}
	
	@Step("...entering Designation...")
	public void enterDesignationName(String designation) {
		eleUtil.waitForElementPresence(designationName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.designationName, designation);
	}
	
	@Step("...clicking Save Button in designation...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}
	
	@Step("...clicking Back Button in designation...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the designation")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the designation")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the designation");
			return false;
		}
		
	}
	
	@Step("...clicking Ok Button in after saving designation...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	@Step("... getting error message already exist designation")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}

	@Step("... checking error message already exist displayed after saving the same designation")
	public boolean isErrorMessageAlreadyExistDisplayedAfterSavingSameDesignation() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message already exist not displayed after saving the same designation");
			return false;
		}
		
	}
	
	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementPresence(this.searchBar, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.searchBar, searchKey);
	}
	
	@Step("... getting text of the searched designation")
	public String getTextOfTheSeachedDesignation(String designation) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+designation+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+designation+"']"));
	}
	
	@Step("...clicking edit Button of the searched designation...")
	public void clickEditButton(String designation) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+designation+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+designation+"')]/following-sibling::td[2]/descendant::button"));
	}
	
	@Step("...clicking Update Button in designation...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}
	
	
	@Step("... getting success message after updating the designation")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displayed after updating the designation")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after upating the designation");
			return false;
		}
	}
	
	
	
	
}
