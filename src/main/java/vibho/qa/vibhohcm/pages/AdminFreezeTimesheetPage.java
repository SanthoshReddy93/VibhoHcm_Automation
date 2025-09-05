package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminFreezeTimesheetPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By clientId=By.id("client_id");
	private By startDateId=By.id("start_date");
	private By endDateId=By.id("end_date");
	private By empId=By.id("emp_id");
	private String employeeName=null;
	private By freezeTS=By.id("freeze_unfreeze");
	private By submitButton=By.xpath("//button[contains(text(),'Submit')]");
	private By msgId=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By valueRequires=By.xpath("//li[text()='This value is required.']");


	//2. Create a page constructor
	public AdminFreezeTimesheetPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions
	
	@Step("..... select client name......")
	public void selectClient(String clientName) {
		eleUtil.waitForElementPresence(this.clientId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(clientId, clientName);
		
	}

	@Step("..... select start date......")
	public void selectStartDate(String startDate) {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.startDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(startDate);
	}

	@Step("..... select start date......")
	public void selectEndDate(String endDate) {
		eleUtil.waitForElementPresence(this.endDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(endDate);
	}
	@Step("..... select one employee randomly......")
	public void selectRandomEmployee() {
		eleUtil.waitForElementPresence(this.empId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		employeeName=eleUtil.selectDropDownIndexByRandomlyIncludingZeroIndex(empId);
	}
	@Step("...select the Unfreeze employee...")
	public void selectOneEmployee() {
		eleUtil.waitForElementPresence(this.empId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(empId, employeeName);
		
	}
	@Step("...select the freeze employee...")
	public void selectFreezeEmployee() {
		eleUtil.waitForElementPresence(this.freezeTS, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(freezeTS, "Freeze");
		
	}
	@Step("...select the Unfreeze employee...")
	public void selectUnFreezeEmployee() {
		eleUtil.waitForElementPresence(this.freezeTS, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(freezeTS, "Unfreeze");
		
	}
	@Step("...click on submit....")
	public void clickOnSubmit() {
		eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(submitButton);
	}
	@Step("...click on ok button after freeze or unfreeze changed")
	public boolean clickOnOKButton() {
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.msgId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doElementIsDisplayed(msgId);
		try {
			eleUtil.doClick(okButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
		//return false;
	}
	@Step("...check value required msg....")
	public boolean valuRequired() {
		try {
			eleUtil.doElementIsDisplayed(valueRequires);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
		
	}
	@Step("... click on cancel button....")
	public boolean clickOnCancel() {
		try {
			eleUtil.doClick(cancelButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
	}

}
