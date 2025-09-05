package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeTimeSheetReportPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By clientId=By.id("client_id");
	private By startDateId=By.id("start_date");
	private By endDateId=By.id("end_date");
	private By submit=By.id("Submit"); 
	

	//2. Create a page constructor
	public EmployeeTimeSheetReportPage(WebDriver driver) {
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
		eleUtil.waitForElementPresence(this.startDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(startDate);
	}

	@Step("..... select end date......")
	public void selectEndDate(String endDate) {
		eleUtil.waitForElementPresence(this.endDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(endDate);
	}
	@Step("...clicking submit  Button...")
	public void clickSubmitButton() {
		eleUtil.waitForElementVisible(this.submit, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.submit);
	}
}
