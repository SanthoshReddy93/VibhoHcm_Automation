package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsLeaveClosingBalancePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By empSelection=By.className("selection");
	private By empContainer=By.id("emp_id");
	private By starDate =By.id("start_date");
	private By endDate=By.id("end_date");
	private By submitButton=By.xpath("(//button[text()='Submit'])[2]");
	private By empName=By.xpath("//table[@id='datatable']//tr/td[2]");
	private By fromDate=By.xpath("//table[@id='datatable']//tr/td[4]");
	private By toDate=By.xpath("//table[@id='datatable']//tr/td[5]");
	private By days=By.xpath("//table[@id='datatable']//tr/td[6]");
	

	//2. Create a page constructor
	public AdminReportsLeaveClosingBalancePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...click on employee container...")
	public void clickOnEmpCotainer() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(empSelection);
	}
	@Step("...select employee randlomly...")
	public void selectOneEmployeeRandomly() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(empContainer);
	}
	@Step("...select start date ...")
	public void selectStartDate(String dateNum) {
		eleUtil.doClick(starDate);
		driver.findElement(By.xpath("//a[text()='"+dateNum+"']")).click();
	}
	@Step("...select end date ...")
	public void selectEndDate(String dateNum) {
		eleUtil.doClick(endDate);
		driver.findElement(By.xpath("//a[text()='"+dateNum+"']")).click();
	}
	@Step("...click on submit button ....")
	public void clickOnSubmit() {
		eleUtil.doClick(submitButton);
	}
	
	@Step("...get employee name in table...")
	public String getEmployeeName() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
		System.out.println("name="+nameSplit1[0]);
		return nameSplit1[0];
	}
	@Step("...get From date in table...")
	public String getFromDate() {
		String fromDate=eleUtil.doElementGetText(this.fromDate);
		System.out.println("fromDate="+fromDate);
		return fromDate;
	}
	@Step("...get to date in table...")
	public String getToDate() {
		String toDate=eleUtil.doElementGetText(this.toDate);
		System.out.println("toDate="+toDate);
		return toDate;
	}
	@Step("...get employee leave closing balance days in table...")
	public String getLeaveClosingBalanceDays() {
		String empLeaveClsoingBalanceDays=eleUtil.doElementGetText(days);
		System.out.println("empLeaveClsoingBalanceDays="+empLeaveClsoingBalanceDays);
		return empLeaveClsoingBalanceDays;
	}

}
