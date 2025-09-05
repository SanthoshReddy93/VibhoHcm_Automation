package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeLeavesPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By applyLeave = By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By leaveType= By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By sickLeaveType= By.xpath("//ul[@id='select2-leave_type_id-results']/li[2]"); 
	private By annualLeaveType= By.xpath("//ul[@id='select2-leave_type_id-results']/li[3]");
	
	private By lopLeaveType= By.xpath("//ul[@id='select2-leave_type_id-results']/li[5]");
	private By casualLeaveType= By.xpath("//ul[@id='select2-leave_type_id-results']/li[4]");
	
	private By selectFromDate = By.id("from_date");
	private By selectEndDate = By.id("to_date");
	private By leaveReason = By.id("reason");
	private By applyEmployeeLeave = By.xpath("//button[@id='submit']");
	private By successMessage=By.xpath("//h2[text()='Leave has been successfully applied...']"); 
	private By alreadyAppliedMessage=By.xpath("//div[@id='swal2-content']");
	
	private By okButton=By.xpath("//button[text()='OK']");
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	
	//2. Create a page constructor
	public EmployeeLeavesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...getting  leaves page URL...")
	public String getLeavesPageURL() {
		return eleUtil.waitForURLContainsAndFetch(10, AppConstants.EMPLOYEE_LEAVES_PAGE_URL_FRACTION_VALUE);
	}
	@Step("...clicking apply leaves button...")
	public void clickApplyLeavesButton() {
		eleUtil.waitForElementPresence(this.applyLeave, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyLeave);
	}
	@Step("...clicking employee leave type button...") 
	public void clickLeaveTypeButton() {  
		eleUtil.waitForElementPresence(this.leaveType, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.leaveType);
	}
	@Step("...select the start date ....")
	public void selectFromDate(String selectFromDate) {
		eleUtil.doClick(this.selectFromDate);
		eleUtil.selectCalenderDate(selectFromDate);
	}
	@Step("...select the end date....") 
	public void selectEndDate(String selectEndDate) {
		eleUtil.doClick(this.selectEndDate);
		eleUtil.selectCalenderDate(selectEndDate);
	}
	@Step("...entering leaves comments...")
	public void enterLeavesReason(String leaveReason) {
		eleUtil.waitForElementPresence(this.leaveReason, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.leaveReason, leaveReason);
	}
	
	@Step("...clicking sick leave...")
	public void clickSickLeave() {
		eleUtil.waitForElementPresence(this.sickLeaveType, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.sickLeaveType);
	}
	
	@Step("...selecting annual leaves...")
	public void clickAnnualLeave() {
		eleUtil.waitForElementPresence(this.annualLeaveType, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.annualLeaveType);
	}
	@Step("...selecting lop leaves ...")
	public void clickLopLeave() {
		eleUtil.waitForElementPresence(this.lopLeaveType, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.lopLeaveType);
	}
	@Step("...selecting casual leaves...")
	public void clickCasualLeave() {
		eleUtil.waitForElementPresence(this.casualLeaveType, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.casualLeaveType);
	}
	
	@Step("...clicking submit leave button...")
	public void clickApplyButton() {
		eleUtil.waitForElementPresence(this.applyEmployeeLeave, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyEmployeeLeave);
	}
	@Step("... getting alert message after enter the dates ")
	public String getAlertMessageAfterEnterDates() {
		eleUtil.waitForElementPresence(this.alreadyAppliedMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.alreadyAppliedMessage);
	}

	@Step("... checking alert message displayed after enter the dates...")
	public boolean isAlertMessageAfterEnterDates() {
		try {
			return eleUtil.getElement(this.alreadyAppliedMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("You have already applied leave(s) on dd-mm-yyyy");
			return true;
		}
	}

	
	@Step("... getting success message after submit the leaves ")
	public String getSuccessMessageAfterApply() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after submit the leave...")
	public boolean isSuccessMessageDisplayedAfterApply() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after submit the leave");
			return false;
		}
	}
	@Step("...clicking Ok Button in employee leave...")
	public boolean clickOkButton1() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
		return true;
	}
	@Step("...clicking Ok Button in employee leave...")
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
		eleUtil.waitForElementVisible(searchBar, AppConstants.DEFAULT_LONG_TIME_OUT ).sendKeys(searchKey);
	}	
}



