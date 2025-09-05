package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminLeavesHistoryPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	
	private By startDateId=By.id("start_date");
	private By endDateId=By.id("end_date");
	private By searchButton=By.xpath("//button[contains(text(),'Search')]");
	private By empContainer=By.id("select2-emp_id-container");
	private By emp_id=By.id("emp_id");
	private By empName=By.xpath("//table[@id='datatable']//tr[1]/td[2]");
	private By empLeaveDays=By.xpath("//table[@id='datatable']//tr[1]/td[5]");
	private By selectedStartDate=By.xpath("//table[@id='datatable']//tr[1]/td[3]");
	private By selectedEndDate=By.xpath("//table[@id='datatable']//tr[1]/td[4]");
	private By actionButton=By.xpath("//table[@id='datatable']//tr[1]/td[9]");
	
	
	private By inputfield=By.className("select2-search__field");
	private By empClick=By.id("select2-emp_id-result-h693-227");
	private By approveButton=By.xpath("//button[contains(text(),'Approve')]");
	
	private By approveButton1=By.xpath("(//button[contains(text(),'Approve')])[1]");
	private By approveButton2=By.xpath("(//button[contains(text(),'Approve')])[2]");
	private By approveButton3=By.xpath("(//button[contains(text(),'Approve')])[3]");
	private By approveButton4=By.xpath("(//button[contains(text(),'Approve')])[4]");
	
	private By rejectButton=By.xpath("//button[contains(text(),'Reject')]");
	private By statusField=By.id("select2-leave_status-container");
	private By leaveStatusid=By.id("leave_status");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private By statusCahangedMsg=By.id("swal2-content");
	private By okMsg=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");
	private By approvedAdminStatus=By.xpath("//table[@id='datatable']//tr[1]/td[7]");
	private By commentsId=By.id("comments");
	private By saveComments=By.xpath("//button[text()='Save']");
	private String employeeName=null;
	private String empApprovedDays=null;
	private String sDate=null;
	private  String eDate=null;
	
	
	//2. Create a page constructor
	public AdminLeavesHistoryPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	@Step("...getting admin Leaves history page url...")
	public String getAdminLeavesHistoryPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_LEAVES_HISTORY_PAGE_URL_FRACTION_VALUE);
		System.out.println("Leaves History Page URL: "+url);
		return url;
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
	
	@Step("...click on search button....")
	public void clickOnSearch() {
		eleUtil.waitForElementPresence(this.searchButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("..get pending employee details....")
	public void getSingleEmployeDetails() {
		employeeName=eleUtil.doElementGetText(empName).toString();//"DEV56)";//
		sDate=eleUtil.doElementGetText(selectedStartDate).toString();//"08-Mar-2024";//
		eDate=eleUtil.doElementGetText(selectedEndDate).toString();//"08-Mar-2024";//
		System.out.println("employee Nmae====="+employeeName);
		System.out.println("employee Nmae====="+sDate);
		System.out.println("employee Nmae====="+eDate);
	}
	
	@Step("....click on actions button...")
	public void clickOnActions() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(actionButton);
		//eleUtil.waitForElementPresence(this.actionButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	
	@Step("....click on actions approve button...")
	public void clickOnApprove() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(approveButton);
		//eleUtil.waitForElementPresence(this.approveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on actions approve button...")
	public void clickOnApprove1() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(approveButton1);
		//eleUtil.waitForElementPresence(this.approveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on actions approve button...")
	public void clickOnApprove2() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(approveButton2);
		//eleUtil.waitForElementPresence(this.approveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on actions approve button...")
	public void clickOnApprove3() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(approveButton3);
		//eleUtil.waitForElementPresence(this.approveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on actions approve button...")
	public void clickOnApprove4() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(approveButton4);
		//eleUtil.waitForElementPresence(this.approveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	
	@Step("....click on actions reject button...")
	public void clickOnReject() throws InterruptedException {
		eleUtil.waitForElementPresence(this.rejectButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		Thread.sleep(5000);
		eleUtil.scrollToViewElement(rejectButton);
		eleUtil.doClick(rejectButton);
		//eleUtil.waitForElementPresence(this.rejectButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("...check exit interview staus msg and click yes...")
	public void clickOnYesForStatusChanged() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doElementIsDisplayed(statusCahangedMsg);
		eleUtil.doClick(yesButton);
		Thread.sleep(5000);
	}
	@Step("...check ok  msg and click on ok...")
	public void clickOnOkStatusChanged() throws InterruptedException {
		Thread.sleep(6000);
		eleUtil.waitForElementPresence(this.okMsg, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.waitForElementPresence(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("...enter a comments..")
	public void enterComments() {
		eleUtil.doSendKeys(commentsId, "rejected");
	}
	@Step("...save enter a comments..")
	public void saveEnteredComments() {
		eleUtil.doClick(saveComments);
	}
	@Step("...select leave status by visible text....")
	public void selectStatus(String status) {
		eleUtil.waitForElementPresence(this.statusField, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectDropDownByVisibleText(leaveStatusid,  status);
	}
	
	@Step("...select the pending employee name...")
	public void selectEmpName() {
		eleUtil.waitForElementPresence(this.empContainer, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		System.out.println("empname"+employeeName);
		//employeeName=eleUtil.doElementGetText(empName).toString();
		employeeName = employeeName.substring(employeeName.indexOf("(") + 1);
		System.out.println("string value:"+employeeName);
		eleUtil.doSendKeys(inputfield, employeeName+"\n");
		//eleUtil.selectDropDownByVisibleText(emp_id, employeeName);
	
	}
	@Step("...select the all employees name...")
	public void selectAllName() {
		eleUtil.waitForElementPresence(this.empContainer, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		System.out.println("empname"+"All");
		eleUtil.doSendKeys(inputfield, "All"+"\n");
	}
	@Step("....click on employee....")
	public void clickOnEmployee() {
		eleUtil.waitForElementPresence(this.empContainer, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("... search employee and select employee")
	public void searchAndSelectEmployee(String employee) {
		eleUtil.doSendKeys(By.xpath("(//input[@type='search'])[2]"), employee);
		WebElement empl=driver.findElement(By.xpath("(//input[@type='search'])[2]"));
		empl.sendKeys(Keys.ENTER);
	}

	@Step("..select the pending employee start date...")
	public void selectStartDateForEmp() {
		eleUtil.waitForElementVisible(this.startDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		sDate=sDate.replaceFirst ("^0*", "");
		System.out.println("replace zero ==="+sDate);
		eleUtil.selectCalenderDate(sDate);
	}
	@Step("..select the pending employee end date...")
	public void selectEndDateForEmp() {
		eleUtil.waitForElementPresence(this.endDateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		System.out.println("enddate"+eDate);
		eDate=eDate.replaceFirst ("^0*", "");
		eleUtil.selectCalenderDate(eDate);
	}
	@Step("...select the start date ....")
	public void selectLeaveStartDate(String selectedStartDate) {
		eleUtil.doClick(this.selectedStartDate);
		eleUtil.selectCalenderDate(selectedStartDate);
	}
	@Step("...select the end date....")
	public void selectLeaveEndDate(String selectedEndDate) {
		eleUtil.doClick(this.selectedEndDate);
		eleUtil.selectCalenderDate(selectedEndDate);
	}
	
	@Step("...select the data approved admin ....")
	public boolean checkApprovedAdminStatus() {
		String adminStatus=eleUtil.doElementGetText(approvedAdminStatus).toString();
		if(adminStatus.contains("Approved")) return true;
		else return false;
	}
	@Step("...select the data approved admin ....")
	public boolean checkRejectedAdminStatus() {
		String adminStatus=eleUtil.doElementGetText(approvedAdminStatus).toString();
		if(adminStatus.contains("Rejected")) return true;
		else return false;
	}
	@Step("...select employee for report test....")
	public void selectEemployee(String employee) {
		eleUtil.waitForElementPresence(this.empContainer, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		employee = employee.substring(employee.indexOf("(") + 1);
		eleUtil.doSendKeys(inputfield, employee+"\n");
	}
	@Step("..get  employee name....")
	public String getEmployeName() {
		employeeName=eleUtil.doElementGetText(empName).toString();//"DEV56)";//
		
		System.out.println("employee Nmae====="+employeeName);
		return employeeName;
	}
	@Step("..get  employee leave days....")
	public String getEmployeLeaveApprovedDays() {
		empApprovedDays=eleUtil.doElementGetText(empLeaveDays).toString();//"DEV56)";//
		
		System.out.println("employee leave approved days====="+empApprovedDays);
		return empApprovedDays;
	}
	

}
