package vibho.qa.vibhohcm.pages;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.checkerframework.checker.index.qual.SubstringIndexUnknown;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminAttendancePage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//1. Private By Locators
	private By logoutLink = By.partialLinkText("Logout");
	private By attendance = By.xpath("//a[contains(text(),'Attendance')]");
	private By regularization = By.xpath("//a[contains(text(),'Regularization')]");

	//locators
	private By tableData=By.id("datatable");
	private By attendanceStatus = By.id("attenstatus");
	private By selectStatus=By.id("empstatus");
	private By selectEmployee=By.id("emp_id");
	private By selectStartDate=By.id("start_date");
	private By selectEndDate=By.id("end_date");
	private By submitButton=By.xpath("//button[@type='submit' and @class='hcm-btn  hcm-btn-primary waves-effect waves-light submit_attendance']");
	private By Todayattendance=By.xpath("//table[@id='datatable']//tr[1]/td[3]");
	private By absentDays=By.xpath("//button[text()='A']");
	private By presetDays=By.xpath("//button[text()='P']");
	private By clickEmployee=By.id("select2-emp_id-container");
	
	//2. Create a page constructor
	public AdminAttendancePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions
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

	@Step("...selecting employee by randmly text to check  attendance...")
	public boolean isEmployeeDispalyedAfterRandomSelection() {
		eleUtil.waitForElementPresence(this.selectEmployee, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(selectEmployee);
		eleUtil.doClick(this.submitButton);
		return isTableDataDispaying();
	}

	@Step("...selecting employee by visible text to check employee displayed...")
	public boolean isEmployeeDisplayedAfterVisibleSelection(String employee,String selectStartDate,String selectEndDate) {
		eleUtil.waitForElementVisible(this.selectStartDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(selectStartDate);
		eleUtil.waitForElementVisible(this.selectEndDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(selectEndDate);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		String Employee=eleUtil.selectDropDownByVisibleText(selectEmployee, employee);
		eleUtil.doClick(this.submitButton);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		String employeeName=driver.findElement(By.xpath("//table[@id='datatable']//td[2]")).getText();
		String empIP=employee.replace(" ", "");
		String empOP=employeeName.replace(" ", "");
		if(empIP.trim().equalsIgnoreCase(empOP.trim())) {
			return true;
		}
		else {
			System.out.println("searching employee data  is not displayed");
			return false;
		}
	}


	@Step("...after selecting employee randamly then check the status of employee....")
	public boolean checkEmployeeStatusAfterDisplayed() {
		eleUtil.waitForElementPresence(selectEmployee, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.selectDropDownByVisibleText(attendanceStatus,"All");
		String Employee=eleUtil.selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(selectEmployee);
		eleUtil.doClick(this.submitButton);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);

		String value=driver.findElement(By.xpath("//table[@id='datatable']//td[3]")).getText();
		System.out.println("tabale value is...."+value);
		if(value.equalsIgnoreCase("A")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "Absent");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}else if (value.equalsIgnoreCase("P")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "Present");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}else if (value.equalsIgnoreCase("L")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "Leave");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}else if (value.equalsIgnoreCase("WFH")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "WFH");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}else if (value.equalsIgnoreCase("H")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "All");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}
		else if (value.equalsIgnoreCase("R")) {
			eleUtil.selectDropDownByVisibleText(attendanceStatus, "All");
			eleUtil.doClick(this.submitButton);
			return isTableDataDispaying();
		}else {
			System.out.println("Data is not displayed");
			return false;
		}

	}	
	@Step("....selecting start date and end date to check attendance on that dates")
	public boolean isSelectingDatesAttendanceDisplay(String selectStartDate,String selectEndDate) {
		eleUtil.waitForElementVisible(this.selectStartDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectStartDate);
		eleUtil.waitForElementVisible(this.selectEndDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectEndDate);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		isEmployeeDispalyedAfterRandomSelection();
		int colno=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("columen numebr"+colno);
		for(int i=3;colno>=i;i++) {
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			System.out.println("i"+i);
			String startDateValue=driver.findElement(By.xpath("//table[@id='datatable']//td["+i+"]")).getText();
			if(startDateValue.isEmpty()) return false;
		}

		return true;
	}

	@Step("...selecting employee by visible text to check if employee is present the not diplay on other like abscent and leave...")
	public boolean isEmployeeNotDisplayedOnPresntIfNotPresent(String employee,String selectStartDate,String selectEndDate) {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int rowNo=0;
		isEmployeeDisplayedAfterVisibleSelection(employee,selectStartDate,selectEndDate);
		if(isEmployeeDisplayedAfterVisibleSelection(employee,selectStartDate,selectEndDate)) {
			String value=driver.findElement(By.xpath("//table[@id='datatable']//td[3]")).getText();
			if(!value.equalsIgnoreCase("P")) {
				eleUtil.selectDropDownByVisibleText(attendanceStatus, "Present");
				eleUtil.doClick(this.submitButton);
				rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
				if(rowNo>1) return true;
			}if(!value.equalsIgnoreCase("L")) {
				eleUtil.selectDropDownByVisibleText(attendanceStatus, "Leave");
				eleUtil.doClick(this.submitButton);
				rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
				if(rowNo>1) return true;
			}if(!value.equalsIgnoreCase("WFH")) {
				eleUtil.selectDropDownByVisibleText(attendanceStatus, "WFH");
				eleUtil.doClick(this.submitButton);
				rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
				if(rowNo>1) return true;
			}else if(value.equalsIgnoreCase("H") || value.equalsIgnoreCase("R") ) {
				rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
				if(rowNo>1) return true;
			}
		}
		return false;	
	}
	
	@Step("...select employee by visible....")
	public void selectEmployeee(String employeeName) {
		eleUtil.waitForElementPresence(this.selectEmployee, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(selectEmployee,employeeName);
	}
	@Step("....clcik on submit button...")
	public void clickOnsubmit() {
		eleUtil.doClick(submitButton);
	}
	@Step("....get today attendance...")
	public String getTodayAttendance() throws InterruptedException {
		Thread.sleep(5000);
		String attendanceToday=eleUtil.doElementGetText(Todayattendance);
		return attendanceToday;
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
	@Step("... click on employee tab button....")
	public void clickOnEmployeeTab() {
		eleUtil.doClick(clickEmployee);
	}
	@Step("... search employee and select employee")
	public void searchANdSelectEmployee(String employee) {
		eleUtil.doSendKeys(By.xpath("(//input[@type='search'])[1]"), employee);
		WebElement empl=driver.findElement(By.xpath("(//input[@type='search'])[1]"));
		empl.sendKeys(Keys.ENTER);
		}
	@Step("...get days in presnet....")
	public String getPresentDays()  throws InterruptedException {
		Thread.sleep(3000);
		List<WebElement> elements=eleUtil.getElements(presetDays);
		int size=elements.size();
		
		String presentDayssize= Integer.toString(size);
		return presentDayssize;
	}
	@Step("...get days in presnet....")
	public String getAbsentDays() throws InterruptedException {
		Thread.sleep(3000);
		List<WebElement> elements=eleUtil.getElements(absentDays);
		int size=elements.size();
		
		String absentDayssize= Integer.toString(size);
		return absentDayssize;
	}
	@Step("...get day in presnet or not....")
	public String getPresentOrNot() throws InterruptedException {
		Thread.sleep(3000);
		String text=eleUtil.doElementGetText(Todayattendance);
		return text;
	}

	// navagite to regularization page
	@Step("...clicking on regularization Tab in the attendance  page ...")
	public AdminRegularizationPage clickOnRegularizationTab() {
		eleUtil.waitForElementPresence(this.regularization, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminRegularizationPage(driver);
	}

}
