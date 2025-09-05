package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminRoleManagementPage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//1. Private By Locators
	private By addRoleButton=By.xpath("//span[contains(text(),'Add Role')]/parent::a");

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By roleName=By.id("role_name");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Role saved successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Role Updated successfully...']");
	private By errorMessageAlreadyExist=By.xpath("//h2[text()='This Role already existed!...']");

	//2. Create a page constructor
	public AdminRoleManagementPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line  
	}
	//3. Create page actions/Methods
	@Step("...getting role management page url...")
	public String getAdminLeaveTypesURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_ROLE_MANAGEMENT_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin role management Page URL: "+url);
		return url;
	}

	@Step("...clicking Add role button...")
	public void clickAddRoleButton() {
		eleUtil.waitForElementPresence(this.addRoleButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addRoleButton);
	}



	@Step("...entering role name...")
	public void enterRoleName(String roleName) {
		eleUtil.waitForElementPresence(this.roleName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.roleName, roleName);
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

	@Step("... getting success message after saving the role")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the role")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after role management saved");
			return false;
		}
	}

	@Step("...clicking Ok Button in after saving role...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

	@Step("... getting error message already exist role ...")
	public String getErrorMessageAlreadyExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyExist);
	}
	
	@Step("... checking error message displayed after saving the same role")
	public boolean isErrorMessageDisplyedAlreadyExistRole() {
		try {
		return eleUtil.getElement(this.errorMessageAlreadyExist).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message is not displayed after same role is added");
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

	@Step("... getting text of the searched role")
	public String getTextOfTheSeachedLeaveType(String role) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[1][text()='"+role+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[1][text()='"+role+"']"));
	}

	@Step("...clicking edit Button of the searched role...")
	public void clickEditButton(String leaveType) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+leaveType+"')]/following-sibling::td[3]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+leaveType+"')]/following-sibling::td[3]/descendant::button"));
		eleUtil.doActionsClick(By.xpath("//td[contains(text(),'"+leaveType+"')]/following-sibling::td[3]/descendant::button/following-sibling::div/a"));
	}

	@Step("...clicking Update Button in role...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}


	@Step("... getting success message after updating the role")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displayed after updating the role")
	public boolean isSuccessMessageDisplyedAfterUpdating() {
		try {
		return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after role updated");
			return false;
		}
	}

}
