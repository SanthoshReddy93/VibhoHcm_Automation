package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminClientManagementPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addClientButton=By.xpath("//span[contains(text(),'Add Client')]/parent::a");
	//span[contains(text(),'Add Client')]/parent::a

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By clientName=By.name("client_name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Client saved successfully..']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Client Updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Client already existed!..']");

	//2. Create a page constructor
	public AdminClientManagementPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting admin client management page url...")
	public String getAdminClientManagementPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_CLIENT_MANAGEMENT_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Client Management Page URL: "+url);
		return url;
	}

	@Step("...clicking Add Client button...")
	public void clickAddClientButton() {
		eleUtil.waitForElementPresence(this.addClientButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addClientButton);
	}

	@Step("...entering Client name...")
	public void enterClientName(String client) {
		eleUtil.waitForElementPresence(clientName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.clientName, client);
	}

	@Step("...clicking Save Button in Client...")
	public void clickSaveButton() {
		eleUtil.waitForElementsVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}

	@Step("...clicking Back Button in Client Management...")
	public void clickBackButton() {
		eleUtil.waitForElementsVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}

	@Step("... getting success message after saving the Client Name")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	
	@Step("... checking success message displayed after saving the Client Name")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message not displayed after saving in client management");
			return false;
		}
	}

	@Step("...clicking Ok Button in after saving Client Name...")
	public void clickOkButton() {
		eleUtil.waitForElementsVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

	@Step("... getting error message already exist client")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}
	
	@Step("... checking error message already exist client displayed after saving the same Client Name")
	public boolean isErrorMessageAlreadyExistDisplayed() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message already exist client not displayed after saving in client management");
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

	@Step("... getting text of the searched Client Name")
	public String getTextOfTheSeachedClient(String client) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+client+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+client+"']"));
	}

	@Step("...clicking edit Button of the searched client management...")
	public void clickEditButton(String client) {
		eleUtil.waitForElementsVisible(By.xpath("//td[contains(text(),'"+client+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+client+"')]/following-sibling::td[2]/descendant::button"));
	}

	@Step("...clicking Update Button in Client Name...")
	public void clickUpdateButton() {
		eleUtil.waitForElementsVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}


	@Step("... getting success message after updating the Client Name")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}

	@Step("... checking success message is displyed after updating the Client Name")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
			return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("client management success message is not displayed afer updating");
			return false;
		}
	}

}
