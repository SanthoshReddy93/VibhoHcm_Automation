package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminNotificationsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	//add Notifications
	private By addNotificationsButton=By.xpath("//span[text()=' Add Notifications']");

	private By notificationsTitle=By.name("title");
	private By employeeApplicableToAll=By.name("applicable_to_all");
	private By employeeNameAndId=By.name("employees[]");
	private By message=By.xpath("//iframe[@title='Rich Text Area']");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");
	private By successMessage=By.xpath("//h2[text()='Notification Sent Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");
	

	//2. Create a page constructor
	public AdminNotificationsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...checking admin notifications page url...")
	public boolean checkAdminNotificationsPageURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_NOTIFICATIONS_PAGE_URL_FRACTION_VALUE);
	}

	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementVisible(searchBar, AppConstants.DEFAULT_LONG_TIME_OUT ).sendKeys(searchKey);
	}

	@Step("...clicking add notifications button...")
	public void clickAddNotificationsButton() {
		eleUtil.waitForElementPresence(this.addNotificationsButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}


	@Step("...entering notifications...")
	public void enterNotificationsTitle(String notifications) {
		eleUtil.waitForElementPresence(this.notificationsTitle, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.notificationsTitle, notifications);
	}

	@Step("...selecting employee applicable")
	public void selectIsAllEmployees(String yesOrNo) {
		if(yesOrNo.toLowerCase().equals("no"))
			eleUtil.doSelectDropDownByVisibleText(this.employeeApplicableToAll, "No");
		else {
			eleUtil.doSelectDropDownByVisibleText(this.employeeApplicableToAll, "All");
		}

	}
	
	
	@Step("...selecting employee by name...")
	public void selectEmployeeForEmployeeChecks(String employeeNameAndId) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndId, employeeNameAndId);
	}

	@Step("...selecting employee by name...")
	public void selectEmployeeByIndex(int index) {
		eleUtil.doSelectDropDownByIndex(this.employeeNameAndId, index);
	}

	@Step("...selecting employee by index randomly...")
	public String selectEmployeeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeNameAndId);
	}
	
	@Step("...entering notifications message...")
	public void enterNotificationsMessage(String message) {
		eleUtil.waitForElementPresence(this.message, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.message, message);
	}

	@Step("...clicking Save Button in notifications...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.doClick(this.saveButton);
	}

	@Step("...clicking Back Button in notifications...")
	public void clickBackButton() {
		eleUtil.scrollToViewElement(this.backButton);
		eleUtil.doClick(this.backButton);
	}

	@Step("... getting success message after saving the notifications")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after saving the notifications")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the notifications");
			return false;
		}

	}

	@Step("...clicking Ok Button in notifications...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}


}
