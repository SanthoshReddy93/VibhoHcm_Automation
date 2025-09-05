package vibho.qa.vibhohcm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsLeaveAvailedPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By empContained=By.id("emp_id");
	private By empSelection=By.className("selection");
	private By allEmp=By.xpath("//li[text()='All']");
	private By viewType=By.xpath("(//span[@class='selection'])[3]");
	private By detailedType=By.xpath("//li[text()='Detailed']");
	private By starDate =By.id("start_date");
	private By endDate=By.id("end_date");
	private By submitButton=By.xpath("(//button[text()='Submit'])[2]");
	private By tableRows=By.xpath("//table[@id='datatable']//tr");
	private By empName=By.xpath("//table[@id='datatable']//tr/td[2]");
	private By days=By.xpath("//table[@id='datatable']//tr/td[6]");


	//2. Create a page constructor
	public AdminReportsLeaveAvailedPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...click on employee container...")
	public void clickOnEmpCotainer() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(empSelection);
	}

	@Step("...select all employee in container...")
	public void selectAllEmp() {
		eleUtil.doClick(allEmp);
	}
	@Step("...click on viewType container....")
	public void clickOnViewContainer() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(viewType);
	}
	@Step("...click on viewType container....")
	public void selectDeatiledView() {
		eleUtil.doClick(detailedType);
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
	@Step("...get table rows...")
	public int getTableRows() throws InterruptedException {
		Thread.sleep(5000);
		int rows=eleUtil.getTotalElementsCount(tableRows);
		System.out.println("rows="+rows);
		return rows;
	}
	@Step("...get employee name in table...")
	public String getEmployeeName() {
		String employeeName=eleUtil.doElementGetText(empName);
		System.out.println("employeename="+employeeName);
		return employeeName;
	}
	@Step("...get employee leaves in table...")
	public String getLeaveAvailedDays() {
		String employeeLeaveDays=eleUtil.doElementGetText(days);
		System.out.println("employeename="+employeeLeaveDays);
		return employeeLeaveDays;
	}
}
