package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeAttendancePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By selectFromDate = By.id("start_date");
	private By selectEndDate = By.id("end_date");
	private By submitButton = By.xpath("(//button[@type='submit'])[2]"); 
	private By viewAttendance = By.xpath("//tbody/tr/td[2]/a[@id='log176']"); 
	private By attendanceStatus = By.id("attenstatus");
	private By tableData=By.id("datatable");
	

	//2. Create a page constructor
	public EmployeeAttendancePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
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
	@Step("...clicking submit leave button...")
	public void clickSubmitButton() {
		eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.submitButton);
	}
	@Step("...clicking submit leave button...")
	public void clickViewAttendanceButton() {
		eleUtil.waitForElementPresence(this.viewAttendance, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.viewAttendance);
	}
	@Step("..... check table data......")
	public boolean isTableDataDispaying() {
		eleUtil.waitForElementPresence(this.tableData, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("no.of.rows....."+r+"no.of.cloumns"+c);
		if(r !=0 ) {

			return true;
		}else {
			System.out.println(" employee data  is not displayed");
			return false;
		}
	}
	public boolean checkEmployeeStatusAfterDisplayed() {
	String value=driver.findElement(By.xpath("//table[@id='datatable']//td[2]/button")).getText();
	System.out.println("tabale value is...."+value);
	if(value.equalsIgnoreCase("A")) {
		eleUtil.selectDropDownByVisibleText(attendanceStatus, "Absent");
		eleUtil.doClick(this.submitButton);
		return isTableDataDispaying();
	}else if (value.equalsIgnoreCase("P")) {
		eleUtil.selectDropDownByVisibleText(attendanceStatus, "Present");
		eleUtil.doClick(this.submitButton);
		return isTableDataDispaying();
	}else {
		System.out.println("Data is not displayed");
		return false;
	}  
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}



