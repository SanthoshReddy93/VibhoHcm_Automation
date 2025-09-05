package vibho.qa.vibhohcm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEmployeeDocumentsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	//employee documents
	private By addEmployeeDocumentsButton=By.xpath("//span[text()='Add Document']");
	private By documentTitle=By.name("doc_title");
	private By employeeNameAndCode=By.id("emp_id");
	private By template=By.name("id");

	private By documentFileChooser=By.id("simage");

	private By saveButton=By.xpath("//button[@value='Save']");
	private By saveAndAddNew=By.xpath("//button[@value='SaveNew']");
	private By cancelButton=By.xpath("//a[text()=' Cancel']");

	private By successMessage=By.xpath("//h2[text()='Employee Document Upload Successfully..']");
	private By okButton=By.xpath("//button[text()='OK']");

	private By updateButton=By.xpath("//button[text()='Update']");

	private By updateSuccessMessage=By.xpath("//h2[text()='Employee Document Upload Successfully..']");

	private By clickEmployee=By.id("select2-emp_id-container");

	private By changeStatus=By.xpath("(//button[@class='hcm-table-btn-success waves-effect waves-light'])[1]");

	private By alertMessage=By.id("swal2-content");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private By statusUpdateSuccessMessage=By.xpath("//h2[text()='Document status updated successfully...']");
	private By okUpdateButton=By.xpath("//button[text()='OK']");



	//2. Create a page constructor
	public AdminEmployeeDocumentsPage(WebDriver driver) {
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

	@Step("...checking admin employee document page url...")
	public boolean getAdminEmployeeDocumentsURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_EMPLOYEE_DOCUMENTS_PAGE_URL_FRACTION_VALUE);
	}

	//add employee checks methods
	@Step("...clicking add employee document button...")
	public void clickAddDocumentButton() {
		eleUtil.waitForElementPresence(this.addEmployeeDocumentsButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("... entering document title...")
	public void enterDocumentTitle(String documentTitle) {
		eleUtil.waitForElementPresence(this.documentTitle, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doSendKeys(this.documentTitle, documentTitle);

	}

	@Step("...selecting employee by name...")
	public void selectEmployee(String employeeNameAndCode) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndCode, employeeNameAndCode);
	}

	@Step("...selecting employee by index randomly...")
	public String selectEmployeeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.employeeNameAndCode);
	}
	@Step("...selecting employee by clicks...")
	public void selectEmployeeByClicks(String employeeNameAndCode) {
		eleUtil.getElement(By.xpath("(//span[@class='select2-selection__arrow'])[1]")).click();
		eleUtil.getElement(By.xpath("//li[@class='select2-results__option' and text() = '"+employeeNameAndCode+"']")).click();
	}

	@Step("...selecting template by name...")
	public void selectTemplateForEmployeeChecks(String template) {
		eleUtil.doSelectDropDownByVisibleText(this.template, template);
	}

	@Step("...selecting Template by index randomly...")
	public String selectTemplateRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(this.template);
	}
	@Step("...selecting Template by clicks...")
	public void selectTemplateByClicks(String template) {
		eleUtil.getElement(By.xpath("(//span[@class='select2-selection__arrow'])[1]")).click();
		eleUtil.getElement(By.xpath("//li[@class='select2-results__option' and text() = '"+template+"']")).click();
	}

	@Step("...choosing document...")
	public void choosingDocumentOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.documentFileChooser);
		eleUtil.waitForElementPresence(this.documentFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.documentFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/attachement documents/"+fileName);
	}
	@Step("...clicking Save button...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.doClick(this.saveButton);
	}

	@Step("...clicking Save and new button...")
	public void clickSaveAndNewButton() {
		eleUtil.scrollToViewElement(this.saveAndAddNew);
		eleUtil.doClick(this.saveAndAddNew);
	}

	@Step("...clicking Cancel button...")
	public void clickCancelButton() {
		eleUtil.scrollToViewElement(this.cancelButton);
		eleUtil.doClick(this.cancelButton);
	}

	@Step("...checking success message is displayed text after employee documents added...")
	public boolean isSuccessMessageDisplayedAfterEmployeeDocumentsAdded() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after employee documents added");
			return false;
		}
	}

	@Step("...checking success message is displayed text after employee documents updated...")
	public boolean isSuccessMessageDisplayedAfterEmployeeDocumentsUpdated() {
		try {
			return eleUtil.getElement(this.updateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("sucess message is not displayed after employee documents updated");
			return false;
		}
	}

	@Step("...clicking Ok button...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.doClick(this.okButton);
	}

	//td[text()='aaaaa']/following-sibling::td[contains(text(),'Bharath R (DEV01)')]/following-sibling::td/div/div/div/a[text()='Edit']
	//td[text()='aaaaa']/following-sibling::td[contains(text(),'Bharath R (DEV01)')]/following-sibling::td/div/div/button

	@Step("...checking is searched employee document displayed...")
	public boolean isEmployeeDocumentDisplayedAfterSearching(String template, String employee) {
		By locator=By.xpath("//td[text()='"+template+"']/following-sibling::td[contains(text(),'"+employee+"')]");
		try {
			return eleUtil.getElement(locator).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("employee document searched is not displayed");
			return false;
		}

	}
	@Step("...clicking drop down button corresponding to the template and employee...")
	public void clickDropdownButton(String template, String employee) {
		By locator=By.xpath("//td[text()='"+template+"']/following-sibling::td[contains(text(),'"+employee+"')]/following-sibling::td/div/div/button");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);

	}
	@Step("...clicking Edit button corresponding to the template and employee...")
	public void clickEditButton(String template, String employee) {
		By locator=By.xpath("//td[text()='"+template+"']/following-sibling::td[contains(text(),'"+employee+"')]/following-sibling::td/div/div/div/a[text()='Edit']");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);

	}

	@Step("... clicking update button ...")
	public void clickUpdateButton() {
		eleUtil.doClick(this.updateButton);
	}
	@Step("... click on employee tab button....")
	public void clickOnEmployeeTab() {
		eleUtil.doClick(clickEmployee);
	}
	@Step("... search employee and select employee")
	public void searchANdSelectEmployee(String employee) {
		eleUtil.doSendKeys(By.xpath("//input[@type='search']"), employee);
		WebElement empl=driver.findElement(By.xpath("//input[@type='search']"));
		empl.sendKeys(Keys.ENTER);
	}
	@Step("...clicking change status button...")
	public void clickChangeStatusButton() {
		eleUtil.doClick(this.changeStatus);
	}





	@Step("... getting alert message after change status...")
	public String getAlertMessageAfterInactive() {
		eleUtil.waitForElementPresence(this.alertMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.alertMessage);
	}

	@Step("... checking alert message displayed after change status...")
	public boolean isSuccessAlertDisplayedAfterInactive() {
		try {
			return eleUtil.getElement(this.alertMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("alert message is not displayed after cancel the claim");
			return false;
		}
	}
	@Step("...clicking yes Button in change status......")
	public void clickYesButton() {
		eleUtil.waitForElementVisible(this.yesButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.yesButton);
	}
	@Step("... getting change status success message after change status...")
	public String getUpdateStatusSuccessMessageAfterInactive() {
		eleUtil.waitForElementPresence(this.statusUpdateSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.statusUpdateSuccessMessage);
	}

	@Step("... checking success message displayed after change status...")
	public boolean isSuccessMessageDisplayedAfterInactive() {
		try {
			return eleUtil.getElement(this.statusUpdateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after cancel the claim");
			return true;
		}
	}
	@Step("...clicking yes Button in change status......")
	public void clickUpdateOkButton() {
		eleUtil.waitForElementVisible(this.okUpdateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okUpdateButton);
	}
}

