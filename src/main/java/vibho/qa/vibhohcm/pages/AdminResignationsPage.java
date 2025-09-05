package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminResignationsPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By noticePeriodTab=By.xpath("//a[contains(text(),'Notice Period')]");
	private By selectMenu = By.id("month");
	private By selectYear=By.xpath("//table[@class='dp_yearpicker dp_body']//tr[3]/td[2]");
	private By selctMonth=By.xpath("//table[@class='dp_monthpicker dp_body']//tr[3]/td[1]");
	private By submitButton=By.xpath("//button[text()='Submit']");
	private String employeName=null;
	private By selectStatus=By.xpath("//table[@id='datatable']//tr[1]/td[8]");
	private By selectEI=By.xpath("//option[@value='E']");
	private By selectP=By.xpath("//option[@value='P']");
	private By selectW=By.xpath("//option[@value='W']");
	private By selectA=By.xpath("//option[@value='A']");
	private By statusCahangedMsg=By.id("swal2-content");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private By commentsforStatus=By.id("resignation_comments"); 
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By okMsg=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");
	private By tabEI=By.xpath("//span[contains(text(),'Exit Interview')]");
	private By eiSelectStatus=By.xpath("//table[@id='datatable2']//tr[1]/td[8]");
	private By empNameloc=By.id("emp_id");
	private By tabApproved=By.xpath("//span[contains(text(),'Approved')]");
	private By clikcOnClear=By.xpath("//i[@class='fas fa-times mr-2']");
	private By tabWithdraw=By.xpath("//span[contains(text(),'Withdraw (')]");
	private String beforechangedEmpName=null;
	private By reasonsTab=By.xpath("//a[contains(text(),'Reasons')]");
	private By clickonEmployee=By.xpath("//span[@aria-labelledby='select2-emp_id-container']");

	//2. Create a page constructor
	public AdminResignationsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions
	@Step("..... based on month select all employee......")
	public void selectMonth() {
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.doClick(selectYear);
		eleUtil.doClick(selctMonth);
		//eleUtil.doClick(submitButton);
	}
	@Step("....click on submit button....")
	public void clickOnSubmitButton() {
		eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on employee....")
	public void clickOnEmployee() {
		eleUtil.waitForElementPresence(this.clickonEmployee, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}

	@Step("... in pending action store data beforeclick on approve ....")
	public String dragTheData()throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		Thread.sleep(5000);
		String employeName=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("employeNmae="+employeName);
		return employeName;		  
	}
	@Step("...select the Exit Interview Status...." )
	public void selectEIStatusFromPending() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(selectEI);
	}

	@Step("...select the Exit Interview Status...." )
	public void selectPendingStatusFromEI() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(selectP);

	}
	@Step("... in pending action  select data and click on  ....")
	public void changePendingStatus() throws InterruptedException {
		Thread.sleep(5000);	
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		int r=driver.findElements(By.xpath("//table[@id='datatable']//tr")).size();
		int c=driver.findElements(By.xpath("//table[@id='datatable']//tr/td")).size();
		System.out.println("no of rows="+r);
		if(r>0) {
			System.out.println("no of rows="+r);
			employeName=dragTheData();
			System.out.println("emplyoeeName="+employeName);
			eleUtil.waitForElementPresence(this.selectStatus, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		}
		else {
			System.out.println("no data presents.......");
		}
	}
	@Step("... in pending action  select data and click on  ....")
	public void changePendingStatus1() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.selectStatus, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
	}
	


	@Step("...check exit interview staus msg and click yes...")
	public void clickOnYesForStatusChanged() {
		eleUtil.doElementIsDisplayed(statusCahangedMsg);
		eleUtil.doClick(yesButton);
	}
	@Step("....send comments status changed...")
	public void commentsForStatusChanged() {
		eleUtil.doSendKeys(commentsforStatus, "ok for status changed ");
	}
	@Step("...save the comments for after yes...")
	public void saveComments() {
		eleUtil.doClick(saveButton);
	}
	@Step("...click on ok button after status changed")
	public boolean clickOnOKButton() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.waitForElementPresence(this.okMsg, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doElementIsDisplayed(okMsg);
		try {
			eleUtil.doClick(okButton);
			return true;
		}catch(NoSuchElementException e) {
			System.out.println(" ok button is not available");
			return false;
		}
		//return false;
	}
	@Step("....click on exit interview tab...")
	public void clickOnExitInterviewTab() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.selectDropDownByVisibleText(empNameloc,employeName);
		//selectMonth();
		clickOnSubmitButton();
		eleUtil.waitForElementPresence(this.tabEI, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in exit inerview  tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				String exitIEmpName=driver.findElement(By.xpath("//table[@id='datatable2']//tr["+i+"]/td[2]")).getText();
				exitIEmpName=exitIEmpName.replace(" ", "");
				beforechangedEmpName=employeName;
				employeName=employeName.replace(" ", "");
				System.out.println("exit Interview tab empname="+exitIEmpName);
				System.out.println("pending to pending empname="+employeName);
				if(employeName.equalsIgnoreCase(exitIEmpName)) {
					eleUtil.scrollToViewElement(this.eiSelectStatus);
					eleUtil.waitForElementPresence(this.eiSelectStatus, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
					//eleUtil.doClick(selectP);
				}else {
					System.out.println("name are not equal.....");
				}

			}
		}else {
			System.out.println("there is no data presents...");
		}
	}
	@Step("...click on exit interview tab ....")
	public void clickExitInterViewTab() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(tabEI);
	}
	@Step("...click on approve ....")
	public void selectApprovedStatusFromPending() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(selectA);
	}

	@Step("...go to on approve tab and check data ....")
	public boolean clickOnApprovedTabCheckData() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.selectDropDownByVisibleText(empNameloc,employeName);
		//selectMonth();
		clickOnSubmitButton();
		eleUtil.waitForElementPresence(this.tabApproved, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in approved  tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				String approvedEmpName=driver.findElement(By.xpath("//table[@id='datatable3']//tr["+i+"]/td[2]")).getText();
				approvedEmpName=approvedEmpName.replace(" ", "");
				employeName=employeName.replace(" ", "");
				System.out.println("exit Interview tab empname="+approvedEmpName);
				System.out.println("pending to pending empname="+employeName);
				if(employeName.equalsIgnoreCase(approvedEmpName)) {
					return true;
				}else System.out.println("emplyoe names are not matched....");return false;
			}
		}
		System.out.println("there is no data...");
		return false;
	}
	@Step("...click on withdraw ....")
	public void selectWithdrawStatusFromExitInterview() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(selectW);
}
	@Step("...click on withdraw ....")
	public void selectWithdrawStatusFromExitInterview1(String withdraw) {
		eleUtil.waitForElementPresence(selectW,1);
		eleUtil.selectDropDownByVisibleText(selectW,withdraw);
}
	@Step("...click on clear all ....")
	public void clickOnclearAll() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(clikcOnClear);
	}
	
	@Step("...go to on withdraw tab and check data ....")
	public boolean clickOnWithdrawTabCheckData(){
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.selectDropDownByVisibleText(empNameloc,beforechangedEmpName);
		//selectMonth();
		clickOnSubmitButton();
	//	Thread.sleep(2000);
		eleUtil.waitForElementPresence(this.tabWithdraw, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		int r=driver.findElements(By.xpath("//table[@id='datatable2']//tr")).size();
		System.out.println("no.of.row in with draw  tab =  "+r);
		if(r>0) {
			for(int i=1;i<=r;i++) {
				String withdrawEmpName=driver.findElement(By.xpath("//table[@id='datatable4']//tr["+i+"]/td[2]")).getText();
				withdrawEmpName=withdrawEmpName.replace(" ", "");
				employeName=employeName.replace(" ", "");
				System.out.println("with draw tab empname="+withdrawEmpName);
				System.out.println("pending to pending empname="+employeName);
				if(employeName.equalsIgnoreCase(withdrawEmpName)) {
					return true;
				}else System.out.println("emplyoe names are not matched....");return false;
			}
		}
		System.out.println("there is no data...");
		return false;
	}
	@Step("...click on withdraw from pending....")
	public void selectWithdrawStatusFromPending() {
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		eleUtil.doClick(selectW);
}
	//navigate to notice period tab
	@Step("...clicking on notice period Tab in the resignations  page ...")
	public AdminNoticePeriodPage clickOnNoticePeriodTab() {
		eleUtil.waitForElementPresence(this.noticePeriodTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminNoticePeriodPage(driver);
	}
	//navigate to  Reasons tab
		@Step("...clicking on notice period Tab in the resignations  page ...")
		public AdminReasnosPage clickOnReasonsTab() {
			eleUtil.waitForElementPresence(this.reasonsTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
			return new AdminReasnosPage(driver);
		}
		@Step("... search employee and select employee")
		public void searchAndSelectEmployee(String employee) {
			eleUtil.doSendKeys(By.xpath("(//input[@type='search'])[5]"), employee);
			WebElement empl=driver.findElement(By.xpath("(//input[@type='search'])[5]"));
			empl.sendKeys(Keys.ENTER);
			}
}
