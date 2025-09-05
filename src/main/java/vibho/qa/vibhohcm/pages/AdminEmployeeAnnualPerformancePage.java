package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEmployeeAnnualPerformancePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By addEmployeeAnnualPerformanceButton=By.xpath("//span[text()='Add Employee Annual Performance']");
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name=\"search\"]");
	private By dropDownMenuButton=By.xpath("//button[@id='dropdownMenuButton' and @class='hcm-dropdown-button hcm-table-actions-db']");
	private By editButton=By.xpath("//a[text()='Edit']");
	//add employee annual performance
	private By employeeNameAndCode=By.id("emp_id");
	private By appraisalDate=By.name("appraisal_date");
	private By appraisalRating=By.name("appraisal_rating");
	private By currentDesignation=By.name("existing_role");
	private By newDesignation=By.name("designation_id");
	private By existingSalary=By.name("existing_salary");
	private By newSalary=By.name("new_salary");
	private By hikePercentage=By.name("percentage_hike");
	private By hrFeedback=By.name("hr_feedback_comments");
	private By employeeFeedback=By.name("employee_feedback_comments");
	private By relationshipManagerFeedback=By.name("relationship_manager_comments");

	private By saveButton=By.xpath("//button[text()=' Save']");
	private By cancelButton=By.xpath("//a[text()=' Cancel']");

	private By successMessage=By.xpath("//h2[text()='Employee Annual Performance Created Successfully..']");
	private By okButton=By.xpath("//button[text()='OK']");

	private By overviewButton=By.xpath("//a[text()=' Overview ']");




	//2. Create a page constructor
	public AdminEmployeeAnnualPerformancePage(WebDriver driver) {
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

	@Step("...checking admin employee annual performance page url...")
	public boolean getAdminEmployeeAnnualPerfromaceURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_EMPLOYEE_ANNUAL_PERFORMANCE_PAGE_URL_FRACTION_VALUE);
	}

	//add employee annual performance

	@Step("...clicking add employee annual performance button...")
	public void clickAddEmployeeAnnualPerformanceButton() {
		eleUtil.waitForElementPresence(this.addEmployeeAnnualPerformanceButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("...selecting employee for annual performace...")
	public void selectEmployeeForAnnualPerformace(String employeeNameAndCode) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndCode, employeeNameAndCode);
	}

	@Step("...selecting employee for annual performace by index randomly...")
	public String selectEmployeeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeNameAndCode);
	}
	@Step("...selecting employee for annual performace...")
	public void selectEmployeeForAnnualPerformaceByClicks(String employeeNameAndCode) {
		eleUtil.getElement(By.xpath("(//span[@class='select2-selection__arrow'])[1]")).click();
		eleUtil.getElement(By.xpath("//li[@class='select2-results__option' and text() = '"+employeeNameAndCode+"']")).click();
	}

	@Step("...selecting employee appraisal date...")
	public void selectEmployeeAppraisalDate(String appraisalDate) {
		eleUtil.waitForElementVisible(this.appraisalDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(appraisalDate);
	}

	@Step("...entering employee appraisal rating from 1 to 5...")
	public void enterEmployeeAppraisalRating(String appraisalRating) {
		eleUtil.waitForElementVisible(this.appraisalRating, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.appraisalRating, appraisalRating);
	}

	@Step("...checking employee current designation displayed...")
	public boolean isEmployeeCurrentDesignationDispalyed() {
		eleUtil.scrollToViewElement(this.currentDesignation);
		try {
			return eleUtil.getElement(this.currentDesignation).isDisplayed();
		}
		catch(NoSuchElementException e) {
			return false;
		}
	}

	@Step("...selecting employee new designation...")
	public void selectEmployeeNewDesignation(String newDesignation) {
		eleUtil.doSelectDropDownByVisibleText(this.newDesignation, newDesignation);
	}

	@Step("...selecting employee new designation by index randomly...")
	public String selectEmployeeNewDesignationRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.newDesignation);
	}

	@Step("...checking employee existing salary displayed...")
	public boolean isEmployeeExistingSalaryDispalyed() {
		eleUtil.scrollToViewElement(this.existingSalary);
		try {
			return eleUtil.getElement(this.existingSalary).isDisplayed();
		}
		catch(NoSuchElementException e) {
			return false;
		}
	}
	@Step("...getting employee existing salary ...")
	public String getEmployeeExistingSalary() {

		return eleUtil.waitForElementPresence(this.existingSalary, AppConstants.DEFAULT_MEDIUM_TIME_OUT).getAttribute("value");

	}

	@Step("...entering employee new salary...")
	public void enterEmployeeNewSalary(String newSalary) {
		eleUtil.waitForElementVisible(this.newSalary, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.newSalary, newSalary);
	}

	@Step("...checking hike percentage displayed...")
	public boolean isEmployeeHikePercentageDispalyed() {
		eleUtil.scrollToViewElement(this.hikePercentage);
		try {
			return eleUtil.getElement(this.hikePercentage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			return false;
		}
	}

	@Step("...entering HR feedback...")
	public void enterHRFeedback(String hrFeedback) {
		eleUtil.waitForElementVisible(this.hrFeedback, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.hrFeedback, hrFeedback);
	}

	@Step("...entering Employee feedback...")
	public void enterEmployeeFeedback(String employeeFeedback) {
		eleUtil.waitForElementVisible(this.employeeFeedback, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.employeeFeedback, employeeFeedback);
	}

	@Step("...entering Relationship manager feedback...")
	public void enterRelationshipManagerFeedback(String relationshipManagerFeedback) {
		eleUtil.waitForElementVisible(this.relationshipManagerFeedback, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.relationshipManagerFeedback, relationshipManagerFeedback);
	}

	@Step("...clicking Save button...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.saveButton);
		eleUtil.doActionsClick(this.saveButton);
	}

	@Step("...checking success message displayed or not")
	public boolean isSuccessMessageDisplayed() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch (NoSuchElementException e) {
			return false;
		}
	}

	@Step("...clicking Ok button...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.okButton);
		eleUtil.doActionsClick(this.okButton);
	}

	@Step("...clicking dropdown menu of employee searched...")
	public void clickDropdownMenuButtonOfSearchedEmployee(String employee) {
		int attempts = 0;
		boolean clicked = false;
		while (attempts < 3) {
			try {
				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("//td[text()='"+employee+"']/following-sibling::td/child::div/div/button[@id='dropdownMenuButton']"));
				eleUtil.doActionsClick(By.xpath("//td[text()='"+employee+"']/following-sibling::td/child::div/div/button[@id='dropdownMenuButton']"));
//				(AppConstants.DEFAULT_LONG_TIME_OUT,By.xpath("//td[text()='"+employee+"']/following-sibling::td/child::div/div/button[@id='dropdownMenuButton']"))
				clicked = true;
                break;
			}
			catch(StaleElementReferenceException e) {
				System.out.println("it is from stale element");
			}
			catch (NoSuchElementException e) {
				System.out.println("it is timeout");
				
			}
			 attempts++;
		}
	}

	@Step("...clicking overview button...")
	public void clickOverviewButton() {
		eleUtil.scrollToViewElement(this.overviewButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, this.overviewButton);
		eleUtil.doActionsClick(this.overviewButton);
	}

	@Step("...checking that annual performance added or not...")
	public boolean isAnnualPerformaceAddedToThatEmployee(String appraisalDate, String currentSalary, String newSalary) {
		try {
			return eleUtil.getElement(By.xpath("//td[text()='"+appraisalDate+"']/following-sibling::td[text()='"+currentSalary+"']/following-sibling::td[text()='"+newSalary+"']")).isDisplayed();
		}
		catch (NoSuchElementException e) {
			return false;
		}


	}




}
