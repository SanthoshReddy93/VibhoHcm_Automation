package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeRegularizationPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By applyRegularization=By.xpath("//a[@class='hcm-btn hcm-btn-primary waves-effect waves-light']");
	private By search=By.xpath("//span[@class='expandable-search-label']");
	private By date=By.id("date");
	private By reason=By.id("reason");
	private By submitButton=By.xpath("(//button[@type='submit'])[2]");
	private By successMessage=By.xpath("//h2[text()='Regularization was successfully applied...']");
	private By okButton=By.xpath("//button[text()='OK']"); 


	//2. Create a page constructor
	public EmployeeRegularizationPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...clicking extendable search bar button...")
	public void clickSearchButton() {
		eleUtil.waitForElementPresence(this.search, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.search);
	}

	@Step("...clicking apply regularization  button...")
	public void clickApplyRegularizationButton() {
		eleUtil.waitForElementPresence(this.applyRegularization, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.applyRegularization);
	}
	@Step("...select the regularization date ....")
	public void regularizationDate(String selectDate) {
		eleUtil.doClick(this.date);
		eleUtil.selectCalenderDate(selectDate);
	}
	@Step("...entering regularization reason...")
	public void enterRegularizationReason(String regularizationReason) {
		eleUtil.waitForElementPresence(this.reason, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsSendKeys(this.reason, regularizationReason);
	}
	@Step("...clicking submit regularization button...")
	public void clickSubmitButton() {
		eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.submitButton);
	}
	@Step("... getting success message after submit the regularization")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after submit the regularization...")
	public boolean isSuccessMessageDisplayedAfterApply() {
		try { 
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after submit the regularization");
			return false;
		}
	}	
	@Step("...clicking Ok Button in employee leave...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

}
