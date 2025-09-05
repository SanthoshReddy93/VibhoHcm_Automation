package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminTimesheetPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By freezeTimsheetButton=By.xpath("//a[contains(text(),'Freeze Timesheet')]");
	private By taskManagementButton=By.xpath("//a[contains(text(),'Task Management')]");
	private By clientId=By.id("client_id");
	private By startDateId=By.id("start_date");
	private By endDateId=By.id("end_date");
	private By empId=By.id("emp_id");
	private By viewButton=By.xpath("//button[contains(text(),'View')]");
	private By tabaleId=By.id("datatable");
	private By msgId=By.id("swal2-content");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private String employeeName=null;
	private By okMsg=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");
	private By approveButton=By.xpath("//a[text()='Approve']");
	private By empClass=By.className("strng_text");


	//2. Create a page constructor
	public AdminTimesheetPage(WebDriver driver) {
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

	@Step("..... select end date......")
	public void selectEndDate(String endDate) {
		eleUtil.waitForElementPresence(this.endDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(endDate);
	}

	@Step("..... select all employee......")
	public void selectAllEmployee(String allemp) {
		eleUtil.waitForElementPresence(this.empId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(empId, allemp);
	}

	@Step("....click on view button....")
	public void clickOnView() {
		eleUtil.doClick(viewButton);
	}

	@Step("...get the table data and approve....")
	public void clickOnApprove() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		System.out.println("no.of rows="+rowNo);
		if(rowNo>0) {
			for(int i=1;i<rowNo;i++) {
				String text=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[4]")).getText();
				System.out.println("approve row text="+text);
				if(text.equals("Approve")) {
					//eleUtil.scrollToViewElement(text);
					employeeName=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[1]")).getText();
					System.out.println("employeeName="+employeeName);
					Thread.sleep(5000);
					driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[4]"));
					eleUtil.scrollToViewElement(approveButton);
					eleUtil.doClick(approveButton);
					break;
				}else {
					continue;
				}
			}
		}
	}
	
	@Step("...get the table data and check employee approved or not....")
	public boolean checkEmployeeStatusApprovedOrNot() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int rowNo=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		System.out.println("no.of rows="+rowNo);
		if(rowNo>0) {
			for(int i=1;i<rowNo;i++) {
				String EmpFromList=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[1]")).getText();
				String text=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[4]")).getText();
				System.out.println("EmpFromList="+EmpFromList);
				System.out.println("employeeName="+employeeName);
				if(EmpFromList.equalsIgnoreCase(employeeName) && (text.equals("Approved")) 	) {
					return true;
					
				}else {
					continue;
				}
			}
		}
		return false;
	}

	@Step("...check the msg and click on yes buttton...")
	public boolean clickOnYesForApproved() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doElementIsDisplayed(msgId);
		try {
			eleUtil.doClick(yesButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
	}
	
	@Step("...select the single employee...")
	public void selectSingleEmployee() {
		eleUtil.waitForElementPresence(this.empId, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectDropDownByVisibleText(empId, employeeName);
		
	}

	
	@Step("...check employee data is displaying or not...")
	public boolean checkEmployeeDetails() {
		eleUtil.waitForElementPresence(this.empClass, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		if(eleUtil.doElementIsDisplayed(empClass)) {
			return true;
		}else {
			return false;
		}
	}

	
	//navigate to freeze timesheet tab
	@Step("...clicking on freeze sheet Tab in the timesheet  page ...")
	public AdminFreezeTimesheetPage clickOnFreezeTimesheetTab() {
		eleUtil.waitForElementPresence(this.freezeTimsheetButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminFreezeTimesheetPage(driver);
	}
	//navigate to  task management tab
	@Step("...clicking on task management Tab in the task management  page ...")
	public AdminTaskManagementPage clickOnTaskManagementTab() {
		eleUtil.waitForElementPresence(this.taskManagementButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminTaskManagementPage(driver);
	}


}
