package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminIdentificationTypePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addIdentificationTypeButton=By.xpath("//span[contains(text(),'Add Identification Type')]/parent::a");
	
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	
	private By identificationTypeName=By.name("identification_name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");
	
	private By successMessageAfterSaving=By.xpath("//h2[text()='Identification saved successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");
	
//	private By editButton=By.xpath("//td[contains(text(),'Automation Identification Type')]/following-sibling::td[2]/descendant::button");
	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Identification Updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Identification already existed!...']");
	
	
	//2. Create a page constructor
	public AdminIdentificationTypePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	//3. Create page actions/Methods
	@Step("...getting admin identification type page url...")
	public String getAdminIdentificationTypePageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_IDENTIFICATION_TYPE_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin identification type Page URL: "+url);
		return url;
	}
	
	@Step("...clicking Add Identification Type button...")
	public void clickAddIdentificationTypeButton() {
		eleUtil.waitForElementPresence(this.addIdentificationTypeButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addIdentificationTypeButton);
	}
	
	@Step("...entering Identification Type...")
	public void enterIdentificationTypeName(String identificationType) {
		eleUtil.waitForElementPresence(identificationTypeName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.identificationTypeName, identificationType);
	}
	
	@Step("...clicking Save Button in identification Type...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}
	
	@Step("...clicking Back Button in identification Type...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the identification Type")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the identification Type")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after Identification type saved");
			return false;
		}
	}
	@Step("...clicking Ok Button in after saving identification Type...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	
	
	@Step("... getting error message already exist identification type")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}
	@Step("... checking error message already exist displayed after saving the same identification Type")
	public boolean isErrorMessageAlreadyExistDisplayed() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println(" error message already exist  is not displayed after same Identification type saved");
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
	
	@Step("... getting text of the searched identification Type")
	public String getTextOfTheSeachedIdentificationType(String identificationType) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+identificationType+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+identificationType+"']"));
	}
	
	@Step("...clicking edit Button of the searched identification Type...")
	public void clickEditButton(String identificationType) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+identificationType+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+identificationType+"')]/following-sibling::td[2]/descendant::button"));
	}
	
	@Step("...clicking Update Button in identification Type...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}
	
	
	@Step("... getting success message after updating the identification Type")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displyed after updating the identification Type")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after Identification type updated");
			return false;
		}
	}

}
