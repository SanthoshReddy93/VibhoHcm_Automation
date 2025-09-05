package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsAttendanceAbsentPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By employeeSelection=By.className("selection");
	private By selectEmployee=By.id("emp_id");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By selectStartDate=By.id("start_date");
	private By selectEndDate=By.id("end_date");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By tableNoOfDaysAbsent=By.xpath("//table[@id='datatable']//tr[1]/td[4]");
	private By employeeInTable=By.xpath("//table[@id='datatable']//tr[1]/td[2]");


	//2. Create a page constructor
	public AdminReportsAttendanceAbsentPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...select the employee....")
	public void selectEmployee() {
		eleUtil.doClick(employeeSelection);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(selectEmployee);
	}
	@Step("...select the status all....")
	public void selectStatusAll() {
		eleUtil.doClick(statusSelection);
		eleUtil.doClick(allStatus);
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
	@Step("..click on submit...")
	public void clickOnSubmit() {
		eleUtil.doClick(submit);
	}
	@Step("..no of days absent ")
	public String getNoOfDaysAbsent() throws InterruptedException {
		Thread.sleep(5000);
		String days=eleUtil.doElementGetText(tableNoOfDaysAbsent);
		System.out.println("days absent:"+days);
		return days;
	}
	@Step("..get employee name in table ")
	public String getEmployeeNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=eleUtil.doElementGetText(employeeInTable);
		System.out.println("emaployee name in absent:"+employeeName);
		return employeeName;
	}
}
