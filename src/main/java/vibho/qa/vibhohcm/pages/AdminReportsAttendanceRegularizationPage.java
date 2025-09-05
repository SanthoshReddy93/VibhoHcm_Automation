package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsAttendanceRegularizationPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By employeeSelection=By.className("selection");
	private By selectEmployee=By.id("emp_id");
	private By allEmployee=By.xpath("//li[text()='All']");
	private By statusSelection=By.xpath("(//span[@class='selection'])[2]");
	private By allStatus=By.xpath("//li[text()='All']");
	private By selectStartDate=By.id("start_date");
	private By selectEndDate=By.id("end_date");
	private By submit =By.xpath("(//button[text()='Submit'])[2]");
	private By tableStatus=By.xpath("//table[@id='datatable']//tr[1]/td[4]");
	private By employeeInTable=By.xpath("//table[@id='datatable']//tr[1]/td[2]");
	private By dateInTable=By.xpath("//table[@id='datatable']//tr[1]/td[5]");

	//2. Create a page constructor
	public AdminReportsAttendanceRegularizationPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...select the employee....")
	public void selectEmployee() {
		eleUtil.doClick(employeeSelection);
		eleUtil.doClick(allEmployee);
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
	public String getStatusInTable() throws InterruptedException {
		Thread.sleep(5000);
		String employeeStatus=eleUtil.doElementGetText(tableStatus);
		System.out.println("employeeStatus= :"+employeeStatus);
		return employeeStatus;
	}
	@Step("..get employee name in table ")
	public String getEmployeeNameInTable() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=eleUtil.doElementGetText(employeeInTable);
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
		System.out.println("length of emp is:"+nameSplit1.length);
		for(int i=(nameSplit1.length-1); i>=0; i--) 
		    System.out.println("myArray["+i+"] : "+ nameSplit1[i]);
//		System.out.println("empName1="+nameSplit[0]);
//		System.out.println("empName1="+nameSplit[1]);
//		System.out.println("empName1="+nameSplit[2]);
//		System.out.println("empName1="+nameSplit[3]);
		return nameSplit1[0];
	}
	@Step("..get attendance date in table ")
	public String getAttendanceDateInTable() throws InterruptedException {
		Thread.sleep(5000);
		String attendanceDate=eleUtil.doElementGetText(dateInTable);
		System.out.println("emaployee attendance date  in table:"+attendanceDate);
		return attendanceDate;
	}

}
