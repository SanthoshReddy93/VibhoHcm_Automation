package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeWorkFromHomePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By applyWrokFromHome = By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By selectStartDate = By.id("from_date");
	private By selectEndDate = By.id("to_date");
	private By reason = By.id("reason");
	private By applyWFH = By.id("submit");
	private By successMessage=By.xpath("//h2[text()='Leave has been successfully applied...']");
	private By okButton=By.xpath("//button[text()='OK']");
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");
	
	
	//2. Create a page constructor
	public EmployeeWorkFromHomePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	@Step("...clicking apply apply work from home button...")
	public void clickApplyWrokFromHomeButton() {
		eleUtil.waitForElementPresence(this.applyWrokFromHome, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyWrokFromHome);
	}
	@Step("...select the start date ....")
	public void selectStartDate(String selectStartDate) {
		eleUtil.doClick(this.selectStartDate);
		eleUtil.selectCalenderDate(selectStartDate);
	}
	@Step("...select the end date....")
	public void selectEndDate(String selectEndDate) {
		eleUtil.doClick(this.selectEndDate);
		eleUtil.selectCalenderDate(selectEndDate);
	}
	@Step("...entering work from home comments...")
	public void enterWrokFromHomeReason(String wFHReason) {
		eleUtil.waitForElementPresence(this.reason, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.reason, wFHReason);
	}
	@Step("...clicking apply apply work from home button...")
	public void clickApplyButton() {
		eleUtil.waitForElementPresence(this.applyWFH, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyWFH);
	}
	@Step("... getting success message after submit the wrok from home")
	public String getSuccessMessageAfterApply() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after submit the wrok from home")
	public boolean isSuccessMessageDisplayedAfterApply() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after submit the wrok from home");
			return false;
		}
	}
	@Step("...clicking Ok Button in wrok from home...")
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
