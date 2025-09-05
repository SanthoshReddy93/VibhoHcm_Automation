package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEcoSystemPracticePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	//add eco system practice
	private By addEcoSystemPracticeButton=By.xpath("//span[text()=' Add Eco System/Practice']");
	private By ecoSystemPractice=By.name("name");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By cancelButton=By.xpath("//a[text()='Cancel']");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessage=By.xpath("//h2[text()='Eco System/Practice Saved Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");

	private By updateButton=By.xpath("//button[text()='Update']");

	private By updateSuccessMessage=By.xpath("//h2[text()='Eco System/Practice Updated Successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Eco System/Practice Already Existed!...']");

	//2. Create a page constructor
	public AdminEcoSystemPracticePage(WebDriver driver) {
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

	@Step("...checking admin eco system practice page url...")
	public boolean getAdminEcoSystemPracticePageURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_ECO_SYSTEM_PRACTICE_PAGE_URL_FRACTION_VALUE);
	}
	
	
	@Step("...clicking add eco system practice button...")
	public void clickAddEcoSystemPracticeButton() {
		eleUtil.waitForElementPresence(this.addEcoSystemPracticeButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	
	
	@Step("...entering eco system practice...")
	public void enterEcoSystemPracticeName(String ecoSystemPractice) {
		eleUtil.waitForElementPresence(this.ecoSystemPractice, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.ecoSystemPractice, ecoSystemPractice);
	}
	
	@Step("...clicking Save Button in eco system practice...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	
	@Step("...clicking Back Button in eco system practice...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the eco system practice")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}
	
	@Step("... checking success message displayed after saving the eco system practice")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the eco system practice");
			return false;
		}
		
	}
	
	@Step("...clicking Ok Button in eco system practice...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	@Step("... getting error message already exist eco system practice")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}

	@Step("... checking error message already exist displayed after saving the same eco system practice")
	public boolean isErrorMessageAlreadyExistDisplayedAfterSavingSameEcoSystemPractice() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message already exist not displayed after saving the same eco system practice");
			return false;
		}
		
	}
	
	
	@Step("... getting text of the searched eco system practice")
	public String getTextOfTheSeachedEcoSystemPractice(String ecoSystemPractice) {
		eleUtil.waitForElementPresence(By.xpath("//td[text()='"+ecoSystemPractice+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//td[text()='"+ecoSystemPractice+"']"));
	}
	//td[text()='banking']/following-sibling::td/following-sibling::td/div/div/button
	
	@Step("...clicking drop down button corresponding to the eco system practice...")
	public void clickDropdownButton(String ecoSystemPractice) {
		By locator=By.xpath("//td[text()='"+ecoSystemPractice+"']/following-sibling::td/following-sibling::td/div/div/button");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		
	}
	
	//td[text()='banking']/following-sibling::td/following-sibling::td/div/div/button/following-sibling::div/a
	@Step("...clicking Edit button corresponding to the eco system practice...")
	public void clickEditButton(String ecoSystemPractice) {
		By locator=By.xpath("//td[text()='"+ecoSystemPractice+"']/following-sibling::td/following-sibling::td/div/div/button/following-sibling::div/a");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		
	}
	
	@Step("...clicking Update Button in eco system practice...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}
	
	
	@Step("... getting success message after updating the eco system practice")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.updateSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.updateSuccessMessage);
	}
	
	@Step("... checking success message displayed after updating the eco system practice")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.updateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after upating the eco system practice");
			return false;
		}
	}

}
