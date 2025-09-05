package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminLeaveTypesPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line

	//private By locators
	private By addLeaveTypeButton=By.xpath("//span[contains(text(),'Add Leave Type')]/parent::a");

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By leaveTypeName=By.id("leave_type_name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Leave type saved successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Leave type updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Leave type already existed!...']");
	//constructor
	public AdminLeaveTypesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting leave types page url...")
	public String getAdminLeaveTypesURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_LEAVE_TYPES_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin leave types Page URL: "+url);
		return url;
	}

	@Step("...clicking Add leave type button...")
	public void clickAddLeaveTypeButton() {
		eleUtil.waitForElementPresence(this.addLeaveTypeButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doActionsClick(this.addLeaveTypeButton);
	}



	@Step("...entering Leave Type name...")
	public void enterLeaveTypeName(String leaveTypeName) {
		eleUtil.waitForElementPresence(this.leaveTypeName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.leaveTypeName, leaveTypeName);
	}


	@Step("...clicking Save Button in Leave Type...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}

	@Step("...clicking Back Button in Leave Type...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}

	@Step("... getting success message after saving the Leave Type")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the leave type")
	public boolean isSuccessMessageDisplayedSavingLeaveType() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the leave type");
			return false;
		}
		
	}

	@Step("...clicking Ok Button in after saving Leave Type...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	@Step("... getting error message already exist leave type")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}
	
	@Step("... checking error message displayed after saving the same leave type")
	public boolean isErrorMessageDisplayedSavingLeaveType() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message is not displayed after saving the same leave type");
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

	@Step("... getting text of the searched leave Type")
	public String getTextOfTheSeachedLeaveType(String leaveType) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+leaveType+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+leaveType+"']"));
	}

	@Step("...clicking edit Button of the searched leave Type...")
	public void clickEditButton(String leaveType) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+leaveType+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+leaveType+"')]/following-sibling::td[2]/descendant::button"));
	}

	@Step("...clicking Update Button in leave Type...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}


	@Step("... getting success message after updating the leave Type")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displayed after updating the leave type")
	public boolean isSuccessMessageDisplayedUpdatingLeaveType() {
		try {
		return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after updating the leave type");
			return false;
		}
		
	}


}
