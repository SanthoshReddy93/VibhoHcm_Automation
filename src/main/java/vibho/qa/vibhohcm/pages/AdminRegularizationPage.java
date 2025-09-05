package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminRegularizationPage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private AdminAttendancePage adminAttandancePage;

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
	private By yesButton=By.xpath("//button[@class='swal2-confirm swal2-styled']");
	private By commentsApproved=By.id("accepted_rejected_comments");
	private By saveButton=By.xpath("//button[@class='btn btn-primary']");
	private By okButton=By.xpath("//button[text()='OK']");
	private By rularizationStatusChangedMsg=By.id("swal2-title");
	private By searchButton=By.className("expandable-search-label");//By.xpath("//button[text()='Submit']");
	private By searchInput=By.id("search");
	private By employeeName=By.xpath("//table[@id='datatable']//tr[1]/td[1]");


	//2. Create a page constructor
	public AdminRegularizationPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}


	//3. Create a page actions
	@Step("..... check table data......")
	public boolean isTableDataDispaying() {
		eleUtil.waitForElementPresence(this.tableData, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		System.out.println("no of rows="+r);
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("no.of.rows....."+r+"no.of.cloumns"+c);
		if(r !=0 ) {

			return true;
		}else {
			System.out.println(" employee data  is not displayed");
			return false;


		}
	}

	@Step("....select pending regularization and approved and check attendance.....")
	public boolean afterRegularizationApproved() {
		String statusCellVal=null;
		boolean val=true;
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		System.out.println("size of rows="+r);
		for(int i=1;i<r;i++) {
			statusCellVal=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[4]")).getText();
			System.out.println("statusCellVal="+statusCellVal);
			if(statusCellVal.equalsIgnoreCase("Pending")) {
				String dateCell=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")).getText();
				String employeeNameCell=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[1]")).getText();
				String dateCell1=dateCell.replaceFirst("^0+(?!$)", "");

				System.out.println("dateCell="+dateCell1);
				System.out.println("employeeNameCell="+employeeNameCell);


				driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);

				driver.findElement(By.xpath("//button[@id='dropdownMenuButton']/ancestor-or-self::table[@id='datatable']//tr["+i+"]/td[6]/div/div/button")).click();
				driver.findElement(By.xpath("//button[@id='dropdownMenuButton']/ancestor-or-self::table[@id='datatable']//tr["+i+"]/td[6]/div/div/div/button[contains(text(),'Approve')]"))
				.click();
				eleUtil.doClick(yesButton);
				eleUtil.doSendKeys(commentsApproved, "approved");
				eleUtil.doClick(saveButton);
				driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
				if(isRularizationStatusChangedDisplayedAfterSaving()) {
					eleUtil.doClick(okButton);
				}
				//eleUtil.doClick(okButton);
				//eleUtil.isElementDisplaydHandleStaleException(attendance, i)
				eleUtil.doClick(attendance);
				eleUtil.selectDropDownByVisibleText(attendanceStatus, "Present");
				String empStatus=selectEmployeeDetails(employeeNameCell, dateCell1, dateCell1);
				if(empStatus.equalsIgnoreCase("P")) return true;
				else return false;

			}
		}
		return val;

	}

	@Step("....select pending regularization and approved and check attendance.....")
	public boolean afterRegularizationRejected() {
		eleUtil.doClick(regularization);
		String statusCellVal=null;
		boolean val=true;
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		System.out.println("size of rows="+r);
		for(int i=1;i<r;i++) {
			statusCellVal=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[4]")).getText();
			System.out.println("statusCellVal="+statusCellVal);
			if(statusCellVal.equalsIgnoreCase("Pending")) {
				String dateCell=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")).getText();
				String employeeNameCell=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[1]")).getText();
				String dateCell1=dateCell.replaceFirst("^0+(?!$)", "");

				System.out.println("dateCell="+dateCell1);
				System.out.println("employeeNameCell="+employeeNameCell);


				driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);

				driver.findElement(By.xpath("//button[@id='dropdownMenuButton']/ancestor-or-self::table[@id='datatable']//tr["+i+"]/td[6]/div/div/button")).click();
				driver.findElement(By.xpath("//button[@id='dropdownMenuButton']/ancestor-or-self::table[@id='datatable']//tr["+i+"]/td[6]/div/div/div/button[contains(text(),'Reject')]"))
				.click();
				eleUtil.doClick(yesButton);
				eleUtil.doSendKeys(commentsApproved, "rejected");
				eleUtil.doClick(saveButton);
				driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
				if(isRularizationStatusChangedDisplayedAfterSaving()) {
					eleUtil.doClick(okButton);
				}
				//eleUtil.doClick(okButton);

				eleUtil.doClick(attendance);

				String empStatus=selectEmployeeDetails(employeeNameCell, dateCell1, dateCell1);
				if(!empStatus.equalsIgnoreCase("P")) return true;
				else return false;

			}
		}
		return val;

	}


	public String selectEmployeeDetails(String employee,String selectStartDate,String selectEndDate) {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementVisible(this.selectStartDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectStartDate);
		eleUtil.waitForElementVisible(this.selectEndDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(selectEndDate);
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		String Employee=eleUtil.selectDropDownByVisibleText(selectEmployee, employee);
		eleUtil.doClick(this.submitButton);
		String value=driver.findElement(By.xpath("//table[@id='datatable']//td[3]")).getText();
		System.out.println("tabale value is...."+value);
		return value;
	}

	@Step("... checking success message displayed after saving the role")
	public boolean isRularizationStatusChangedDisplayedAfterSaving() {
		try {
			return eleUtil.getElement(this.rularizationStatusChangedMsg).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after role management saved");
			return false;
		}
	}

	@Step("...click On search button")
	public void clickOnSearch() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(searchButton);
	}
	@Step("...send emaployee name to search ")
	public void sendEmployeeNameToSearch(String employeeName) {
		eleUtil.doSendKeys(searchInput, employeeName);
	}
	@Step("...send reason to search ")
	public void sendReasonToSearch(String reason) {
		eleUtil.doSendKeys(searchInput, reason); 
	}
	@Step("..get regularization employee name....")
	public String getEmployeeName() throws InterruptedException {
		Thread.sleep(5000);
		String employeeName=eleUtil.doElementGetText(this.employeeName);
		System.out.println("emaployee name in regularization:"+employeeName);
		String[] nameSplit=employeeName.split("\\(");
		String[] nameSplit1=nameSplit[1].split("\\)");
		System.out.println("length of emp is:"+nameSplit1.length);
		for(int i=(nameSplit1.length-1); i>=0; i--) 
			System.out.println("myArray["+i+"] : "+ nameSplit1[i]);

		return nameSplit1[0];

	}
}
