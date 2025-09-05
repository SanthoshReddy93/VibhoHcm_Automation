package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminManagementPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addManagementButton=By.xpath("//span[text()=' Add Management']/parent::a");
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By employeeSelector=By.xpath("//select[@name='emp_id']");
	private By managementDescription=By.xpath("//input[@placeholder='Enter Management Description']");
	private By emailId=By.name("email");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Management Saved Successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By editButton=By.xpath("//td[contains(text(),'Automation Designation')]/following-sibling::td[2]/descendant::button");
	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Management Updated successfully...']");


	//2. Create a page constructor
	public AdminManagementPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	
	@Step("...getting admin management page url...")
	public String getAdminManagementPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_MANAGEMENT_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin management Page URL: "+url);
		return url;
	}
	
	@Step("...clicking Add management button...")
	public void clickAddManagementButton() {
		eleUtil.waitForElementPresence(this.addManagementButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addManagementButton);
	}
	
	@Step("...selecting employee to add management...")
	public void selectEmployeeToAddManagement(String employee) {
		eleUtil.waitForElementPresence(this.employeeSelector, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		driver.findElement(By.xpath("//span[@class='select2-selection__arrow']")).click();
		driver.findElement(By.xpath("//li[@class='select2-results__option' and text() = '"+employee+"']")).click();
		
//		eleUtil.doClick(this.employeeSelector);
//		eleUtil.doSelectDropDownByVisibleText(this.employeeSelector, employee);
	}
	
	@Step("...entering management description...")
	public void enterManagementDescription(String managementDescription) {
		eleUtil.waitForElementPresence(this.managementDescription, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.managementDescription, managementDescription);
	}
	
	@Step("...getting email id of the employee...")
	public void getEmailId() {
		eleUtil.waitForElementPresence(this.emailId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doElementGetText(this.emailId);
	}
	
	@Step("...clicking Save Button in management...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}
	
	@Step("...clicking Back Button in management...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}
	
	@Step("... getting success message after saving the management")
	public String getSuccessMessageAfterSaving() {
		eleUtil.getElement(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}
	
	@Step("... checking success message displayed after saving the management")
	public boolean isSuccessMessageDisplyedAfterSaving() {
		try {
		return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the management");
			return false;
		}
	}
	
	@Step("...clicking Ok Button in after saving management...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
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
	
	@Step("... getting text of the searched management")
	public String getTextOfTheSeachedDesignation(String management) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+management+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+management+"']"));
	}
	
	@Step("...clicking edit Button of the searched management...")
	public void clickEditButton(String designation) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+designation+"')]/following-sibling::td[2]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+designation+"')]/following-sibling::td[2]/descendant::button"));
	}
	
	@Step("...clicking Update Button in management...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}
	
	
	@Step("... getting success message after updating the management")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}
	
	@Step("... checking success message displayed after updating the management")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
		return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message not displayed after updating the management");
			return false;
		}
	}

}
