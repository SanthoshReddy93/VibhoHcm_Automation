package vibho.qa.vibhohcm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminPayRunsPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	private By addPayRun=By.xpath("//span[contains(text(), 'Add Pay run')]");
	private By selectMenu = By.id("pay_period_month_year");
	private By selectYear=By.xpath("//table[@class='dp_yearpicker dp_body']//tr[3]/td[2]");
	private By selctMonth=By.xpath("//table[@class='dp_monthpicker dp_body']//tr[2]/td[1]");
	private By okButton=By.xpath("//button[text()='OK']");
	private By selectPayDate=By.id("pay_date");
	private By allEmpContainer=By.className("selection");
	private By selectNoToAllEmp=By.xpath("//li[text()='No']");//id("select2-applicable_to_all-result-g39r-No");
	private By clickOneEmp=By.xpath("//span[text()='Select']");
	private By selctOneEmployeeContainer=By.className("mySelectAlt");//id("employees");
	private By clickOnSelectEmp=By.xpath("//div[@id='employees_id']");
	private By clickOnEmployee=By.id("employees");

	private By SearchEmployee=By.xpath("(//input[@type='text'])[2]"); 
	private By selectAllCheckBox=By.xpath("(//input[@type='checkbox'])[2]");
	private By selectLOP=By.id("is_lop_enabled");

	private By payRunSucessMsg=By.xpath("//div[contains(text(),'Payrun Created Successfully...')]");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By nextButton=By.xpath("//a[contains(text(),'Next')]");
	private By processPayRoll=By.xpath("//a[contains(text(),'Process Payroll')");
	private By processPayRollDisplayMsg=By.xpath("//div[contains(text(),'Do you wish to continue to process payroll?')]");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private By submittButton=By.xpath("//button[contains(text(),'Submit')]");
	private By processPayRollButton=By.xpath("//a[text()='Process Payroll']");
	private By paymentStatus=By.className("hcm-icon-select");
	private By clickSortingPayDate=By.xpath("//th[@aria-label='Pay Date: activate to sort column ascending']");
	private By inprogress=By.xpath("//li[text()='In Progress']");
	private By processed=By.xpath("//li[text()='Processed']");
	private By dropdownButton=By.xpath("(//button[@id='dropdownMenuButton'])[2]");
	private By processButton=By.xpath("//a[text()='Process']");
	//private By yesButton=By.xpath("//button[text()='Yes']");
	private By selectMenuPayRun = By.id("month");
	private By selectYearPayRun=By.xpath("//table[@class='dp_yearpicker dp_body']//tr[3]/td[2]");
	private By selctMonthPayRun=By.xpath("//table[@class='dp_monthpicker dp_body']//tr[1]/td[3]");
	private By submitButton=By.id("Submit");
	private By backButton=By.xpath("//span[text()='Back']");

	//2. Create a page constructor
	public AdminPayRunsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	@Step("...click on add pay run ...")
	public void clickOnAddPayRun() {
		eleUtil.doClick(addPayRun);
	}

	@Step("..... select  month and year ......")
	public void selectMonth() {
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.doClick(selectYear);
		eleUtil.doClick(selctMonth);
	}

	@Step("..... select  month and year ......")
	public void selectMonth1() {
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectZebraCalenderDate(this.selectMenu,"Dec-2024");
	}
	@Step("..... select  month and year ......")
	public void selectMonth2(String month) {
		eleUtil.waitForElementPresence(this.selectMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectZebraCalenderDate(this.selectMenu,month);
	}

	@Step("...get the month and year....")
	public void getTheMonthAndYear() {
		String month=eleUtil.getElement(selctMonth).toString();
		String monthYear=eleUtil.doElementGetText(selectMenu);
		System.out.println("monthYear:"+monthYear);
	}
	@Step("..... select  end pay date......")
	public void clickOnSelectPayDate(String date) {
		eleUtil.waitForElementPresence(this.selectPayDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectCalenderDate(date);
	}
	@Step("..... select no to all employee applicable......")
	public void clickOnApplicableToAll() {
		eleUtil.waitForElementPresence(this.allEmpContainer, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		//eleUtil.selectDropDownByVisibleText(allEmpContainer, "No");
	}
	@Step("..... select not to all employee......")
	public void selectNoToAllemployee() {
		eleUtil.doClick(selectNoToAllEmp);
	}
	@Step("..... cilck on container select one  employee and select one employee......")
	public void clickOnOneEmployeeContainer() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(clickOneEmp);
		//eleUtil.waitForElementPresence(this.clickOneEmp, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(selctOneEmployeeContainer);
	}
	@Step("....click on select employee....")
	public void clickOnSelectEmployee() {
		eleUtil.doClick(clickOnSelectEmp);
	}
	@Step("....click on select employee....")
	public void clickOnSelectEmployee(String employee) throws InterruptedException {
		//eleUtil.waitForElementPresence(this.clickOnSelectEmp, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//driver.findElement(clickOnSelectEmp).sendKeys(Keys.ENTER);
		//eleUtil.doclickUsingJavaScript(this.clickOnSelectEmp);
		Select dropdown = new Select(driver.findElement(By.id("employees")));
		dropdown.selectByVisibleText("Nadan Thall (DEV78)");
		Thread.sleep(5000);
	}

	@Step("... search employee...")
	public void searchEmployee(String employee) throws InterruptedException {
		Thread.sleep(2000);
		//eleUtil.scrollToViewElement(By.xpath("(//input[@type='text'])[2])"));
		//eleUtil.doActionsClick(By.xpath("(//input[@type='text'])[2])"));
		eleUtil.doActionsSendKeys(By.xpath("(//input[@type='text'])[2]"), employee);
	}
	@Step("... search employee...")
	public void searchANdSelectEmployee(String employee) {
		eleUtil.doSendKeys(By.xpath("(//input[@type='text'])[2]"), employee);
		WebElement empl=driver.findElement(By.xpath("(//input[@type='text'])[2]"));
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String employee) {
		eleUtil.doSendKeys(SearchEmployee, employee);
	}


	@Step("....select on all check box....")
	public void selectOnAllCheckBox() {
		eleUtil.waitForElementPresence(this.selectAllCheckBox, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(selectAllCheckBox);
	}
	@Step("...selecting claim type by name...")
	public void selectLopType(String employeeLop) {
		eleUtil.doSelectDropDownByVisibleText(this.selectLOP, employeeLop);
	}

	@Step("...selecting claim type by index randomly...")
	public String selectLopTypeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.selectLOP);
	} 
	@Step("....click on submit button....")
	public void clickOnSaveButton() {
		eleUtil.waitForElementPresence(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}
	@Step("... checking success message after creating pay run....")
	public boolean isSuccessMessageDisplayedAfterPayRun() throws InterruptedException{
		try {
			Thread.sleep(9000);
			return eleUtil.getElement(this.payRunSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after pay run    ");
			return false;
		}

	}
	@Step("....click on ok button....")
	public void clickOnOkButton() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(okButton);

	}

	@Step("....click on next button....")
	public void clickOnNextButton() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.scrollToViewElement(nextButton);
		eleUtil.doClick(nextButton);
	}
	@Step("....click on process pay roll  button....")
	public void clickOnProcessPayRollButton() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.scrollToViewElement(processPayRoll);
		eleUtil.doClick(processPayRoll);

	}
	@Step("... checking success message after creating pay run....")
	public boolean continueDisplayedMessagePlayRoll() throws InterruptedException{
		try {
			Thread.sleep(2000);
			return eleUtil.getElement(this.processPayRollDisplayMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}
	@Step("....click on yes button....")
	public void clickOnYesButton() {
		eleUtil.waitForElementPresence(this.yesButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on submit button....")
	public void clickOnSubmittButton() {
		eleUtil.waitForElementPresence(this.submittButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
	}
	@Step("....click on process pay roll  button....")
	public void clickOnProcessPayRoll() {
		eleUtil.scrollToViewElement(processPayRollButton);
		eleUtil.doClick(processPayRollButton);

	}
	@Step("...click on sorting pay date...")
	public void clickOnSortingPayDate() {
		eleUtil.doClick(clickSortingPayDate);
	}
	@Step("...select payment container...")
	public void clickOnPaymentStatusContainer() {
		eleUtil.doClick(paymentStatus);
	}
	@Step("...select inprogress status...")
	public void clickOnInprogess() {
		eleUtil.doClick(inprogress);
	}
	@Step("...select inprogress status...")
	public void clickOnProcessed() {
		eleUtil.doClick(processed);
	}
	@Step("...get the  date column value... ")
	public String getDateFromTable() {
		String date=driver.findElement(By.xpath("//table[@id='datatable']//tr[1]/td[2]")).getText();
		System.out.println("date:"+date);
		//		String[] arrOfStr = date.split("-");
		//		return arrOfStr[1]+"-"+arrOfStr[2];
		return date;


	}
	@Step("...select inprogress status...")
	public void clickOnActionsButton() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(dropdownButton);
	}
	@Step("...click on process...")
	public void clickOnProcessButton() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(processButton);
	}
	@Step("...check the date in reports ")
	public String getPeriodDateTaxAmount(String month,String empName) throws InterruptedException {
		Thread.sleep(5000);
		String empNum=null;
		String date=null;
		String taxAmount=null;
		int rowNum=1;
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		for(int i=1;i<=10;i++) {
			Thread.sleep(3000);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")));
			date=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")).getText();
			System.out.println("period date = "+date);
			rowNum=i+1;
			if(month.equalsIgnoreCase(date)) { 
				Thread.sleep(3000);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("(//button[@id='dropdownMenuButton'])["+rowNum+"]")));
				driver.findElement(By.xpath("(//button[@id='dropdownMenuButton'])["+rowNum+"]")).click();
				//WebElement element=driver.findElement(By.xpath("(//a[text()=' View '])["+i+"]"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("(//a[text()=' View '])["+i+"]")));
				Thread.sleep(3000);
				driver.findElement(By.xpath("(//a[text()=' View '])["+i+"]")).click();
				List<WebElement> elements=driver.findElements(By.xpath("//table[@id='datatable']/tbody/tr/td[1]/div//p//b"));
				int size=elements.size();
				System.out.println("size="+size);
				for(int j=2;j<=size;j=j+2) {
					empNum=driver.findElement(By.xpath("(//table[@id='datatable']/tbody/tr/td//div//p//b)["+j+"]")).getText();
					System.out.println("employee num = "+empNum);
					int taxSize=1;
					if(empNum.equalsIgnoreCase(empName)) {
						taxAmount=driver.findElement(By.xpath("(//table[@id='datatable']/tbody/tr/td[4]//p[text()=' Tax'])["+taxSize+"]/following::input[@name='deductions']")).getAttribute("value");
						System.out.println("tax amount in period date = "+taxAmount);
						break;
					}else {
						taxSize++; 
						continue;
					}
				}if(empNum.equalsIgnoreCase(empName)) break;

				eleUtil.doClick(backButton);
				clickOnPaymentStatusContainer();
				clickOnProcessed();
				Thread.sleep(5000);

			}
		}


		return taxAmount;
	}

}