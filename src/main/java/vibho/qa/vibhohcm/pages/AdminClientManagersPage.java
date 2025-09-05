package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminClientManagersPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line

	//private By locators
	private By addClientManagerButton=By.xpath("//span[contains(text(),'Add Client Manager')]/parent::a");
	//span[contains(text(),'Add Client Manager')]/parent::a
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By clientName=By.name("client_id");
	private By clientManagerName=By.name("name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Client Manager saved successfully..']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Client Manager updated successfully..']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Client Manager already existed!..']");
	public AdminClientManagersPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting admin client Managers page url...")
	public String getAdminClientPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_CLIENT_MANAGERS_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Client Managers Page URL: "+url);
		return url;
	}

	@Step("...clicking Add Client Manager button...")
	public void clickAddClientManagerButton() {
		eleUtil.waitForElementPresence(this.addClientManagerButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addClientManagerButton);
	}
	
	@Step("...Selecting Client name...")
	public void selectClientName(String client) {
		eleUtil.waitForElementPresence(this.clientName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.clientName, client);
	}
	
	@Step("...Selecting Client name...")
	public void selectClientNameByIndex(int clientIndex) {
		eleUtil.waitForElementPresence(this.clientName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.clientName, clientIndex);
	}
	
	

	@Step("...entering Client Manager name...")
	public void enterClientManagerName(String clientManagerName) {
		eleUtil.waitForElementPresence(this.clientManagerName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.clientManagerName, clientManagerName);
	}

	@Step("...clicking Save Button in Client Manager...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}

	@Step("...clicking Back Button in Client Manager...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}

	@Step("... getting success message after saving the Client Manager")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the Client Manager")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException ex)
		{
			System.out.println("Success Message not displayed after saving client manager");
			return false;
			
		}
	}

	@Step("...clicking Ok Button in after saving Client Manager...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	@Step("... getting error message already exist client manager")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}
	
	@Step("... checking error message already exist displayed after saving same the Client Manager")
	public boolean isErrorMessageAlreadyExistDisplayed() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException ex)
		{
			System.out.println("error message already exist displayed after saving same the Client Manager not displayed");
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

	@Step("... getting text of the searched Client Manager")
	public String getTextOfTheSeachedClientManager(String clientManager) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[3][text()='"+clientManager+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[3][text()='"+clientManager+"']"));
	}

	@Step("...clicking edit Button of the searched client Manager...")
	public void clickEditButton(String clientManager) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+clientManager+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+clientManager+"')]/following-sibling::td[2]/descendant::button"));
	}

	@Step("...clicking Update Button in Client Name...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}


	@Step("... getting success message after updating the Client Manager")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displayed after updating the Client Manager")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		return eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}




}
