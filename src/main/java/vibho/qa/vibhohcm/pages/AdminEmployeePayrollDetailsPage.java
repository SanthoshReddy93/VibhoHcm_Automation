package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEmployeePayrollDetailsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By addEmployeePayrollDetailsButton=By.xpath("//span[contains(text(),'Add Employee Payroll Details')]/parent::a");
	
	//employee payroll details
	
	private By employeeNameAndCode=By.id("employee_id");
	private By pANNumber=By.name("PAN");
	private By uANNumber=By.name("UAN");
	private By pFAccountNumber=By.name("PF_ACCOUNT_NO");
	private By cTC=By.name("CTC");
	private By monthlyPay=By.name("monthly_pay");
	
	//earnings
	private By otherAllowances=By.id("other allowences");
	private By credits=By.id("Credits");
	private By basic=By.id("Basic");
	private By hRA=By.id("HRA");
	private By medicalAllowances=By.id("Medical allowances");
	private By conveyance=By.id("Conveyance");
	private By otherBenefits=By.id("Other Benefits");
	
	//deductions
	private By tDSS=By.id("TDSSS");
	private By pF=By.id("PF");
	private By tDS=By.id("TDS");
	private By pT=By.id("PT");
	private By esi=By.id("Esi");
	// totals
	private By grossTotal=By.id("GROSS_TOTAL");
	private By deductions=By.id("DEDUCTIONS");
	private By netPay=By.id("NET_PAY");
	private By hourlyRate=By.id("Hourly_Rate");
	
	private By saveButton=By.xpath("//button[text()=' Save']");
	private By sucessmsg=By.xpath("//h2[contains(text(),'Successfully')]");
	private By okButton=By.xpath("//button[text()='OK']");
	
	private By searchButton=By.className("expandable-search-label");//By.xpath("//button[text()='Submit']");
	private By searchInput=By.id("search");
	private By viewButton=By.xpath("//a[text()='View ']");
	
	//2. Create a page constructor
	public AdminEmployeePayrollDetailsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	//3. Create page actions/Methods
	
	@Step("...getting Admin Employee Payroll details page url...")
	public String getEmployeeHomePageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.ADMIN_EMPLOYEE_PAYROLL_DETAILS_URL_FRACTION_VALUE);
		System.out.println("admin employee payroll details page url: "+url);
		return url;
	}
	
	
	@Step("...clicking Add Employee Payroll details button...")
	public void clickAddEmployeePayrollDetailsButton() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_MEDIUM_TIME_OUT, this.addEmployeePayrollDetailsButton);
		eleUtil.doClick(this.addEmployeePayrollDetailsButton);
	}
	
	@Step("...selecting Employee name and Code...")
	public void selectEmployeeNameAndCode(String employeeNameAndCode) {
		eleUtil.waitForElementVisible(this.employeeNameAndCode, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndCode, employeeNameAndCode);
	}
	
	@Step("...selecting Employee name and Code by index ...")
	public void selectEmployeeNameAndCodeByIndex(int index) {
		eleUtil.waitForElementVisible(this.employeeNameAndCode, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(this.employeeNameAndCode, index);
	}
	
	@Step("...entering PAN Number...")
	public void enterPANNumber(String pANNumber) {
		eleUtil.waitForElementVisible(this.pANNumber, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.pANNumber, pANNumber);
	}
	
	@Step("...entering UAN Number...")
	public void enterUANNumber(String uANNumber) {
		eleUtil.waitForElementVisible(this.uANNumber, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.uANNumber, uANNumber);
	}
	
	@Step("...entering pf account Number...")
	public void enterPFAccountNumber(String pFAccountNumber) {
		eleUtil.waitForElementVisible(this.pFAccountNumber, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.pFAccountNumber, pFAccountNumber);
	}
	
	@Step("...entering CTC...")
	public void enterCTC(String cTC) {
		eleUtil.waitForElementVisible(this.cTC, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.cTC, cTC);
	}
	
	@Step("...entering Monthly Pay...")
	public void enterMonthlyPay(String monthlyPay) {
		eleUtil.waitForElementVisible(this.monthlyPay, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.monthlyPay, monthlyPay);
	}
	
	//Earnings methods/actions
	@Step("...entering otherAllowances in earnings...")
	public void enterOtherAllowances(String otherAllowances) {
		eleUtil.scrollToViewElement(this.otherAllowances);
		eleUtil.waitForElementVisible(this.otherAllowances, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.otherAllowances, otherAllowances);
	}
	
	@Step("...entering credits in earnings...")
	public void enterCredits(String credits) {
		eleUtil.waitForElementVisible(this.credits, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.credits, credits);
	}
	
	@Step("...entering Basic in earnings...")
	public void enterBasic(String basic) {
		eleUtil.scrollToViewElement(this.basic);
		eleUtil.waitForElementVisible(this.basic, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.basic, basic);
	}
	
	@Step("...entering HRA in earnings...")
	public void enterHRA(String hRA) {
		eleUtil.waitForElementVisible(this.hRA, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.hRA, hRA);
	}
	
	@Step("...entering Medical allowances in earnings...")
	public void enterMedicalAllowances(String medicalAllowances) {
		eleUtil.waitForElementVisible(this.medicalAllowances, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.medicalAllowances, medicalAllowances);
	}
	
	@Step("...entering conveyance in earnings...")
	public void enterConveyance(String conveyance) {
		eleUtil.waitForElementVisible(this.conveyance, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.conveyance, conveyance);
	}

	@Step("...entering other benefits in earnings...")
	public void enterOtherBenefits(String otherBenefits) {
		eleUtil.waitForElementVisible(this.otherBenefits, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.otherBenefits, otherBenefits);
	}
	
	//Deductions methods/actions
	
	@Step("...entering TDSS in deductions...")
	public void enterTDSS(String tDSS) {
		eleUtil.scrollToViewElement(this.tDSS);
		eleUtil.waitForElementVisible(this.tDSS, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.tDSS, tDSS);
	}
	
	@Step("...entering PF in deductions...")
	public void enterPF(String pF) {
		eleUtil.waitForElementVisible(this.pF, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.pF, pF);
	}
	
	@Step("...entering TDS in deductions...")
	public void enterTDS(String tDS) {
		eleUtil.waitForElementVisible(this.tDS, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.tDS, tDS);
	}
	
	@Step("...entering PT in deductions...")
	public void enterPT(String pT) {
		eleUtil.waitForElementVisible(this.pT, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.pT, pT);
	}
	
	@Step("...entering Esi in deductions...")
	public void enterEsi(String esi) {
		eleUtil.waitForElementVisible(this.esi, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.esi, esi);
	}
	
	
	
	@Step("...getting Deductions...")
	public String gettingDeductions() {
		eleUtil.waitForElementVisible(this.deductions, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.deductions);
	}
	
	@Step("...getting Net Pay...")
	public String gettingNetPay() {
		eleUtil.waitForElementVisible(this.netPay, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.netPay);
	}
	
	@Step("...entering Hourly rate...")
	public void enterHourlyRate(String hourlyRate) {
		eleUtil.waitForElementVisible(this.hourlyRate, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.hourlyRate, hourlyRate);
	}
	
	@Step("...clicking Save Button in Add Employee Payroll details ...")
	public void clickSaveButtonInAddEmployeePayrollDetails() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_MEDIUM_TIME_OUT, this.saveButton);
		eleUtil.doClick(this.saveButton);
	}

	
	@Step("...getting Gross Total...")
	public String gettingGrossTotal() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.scrollToViewElement(this.grossTotal);
		eleUtil.waitForElementVisible(this.grossTotal, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		String grossTatalValue=driver.findElement(By.id("GROSS_TOTAL")).getAttribute("value");
		System.out.println("getting graossTotal ="+grossTatalValue);
		return grossTatalValue;
		
	}
	@Step("...getting Basic value...")
	public String firstBasicVal() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.scrollToViewElement(this.basic);
		eleUtil.waitForElementVisible(this.basic, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		String basicValue=driver.findElement(By.id("Basic")).getAttribute("value");
		System.out.println("basicValue ="+basicValue);
		return basicValue;
	}
	@Step("...getting monthly pay...")
	public String gettingMonthlyPay()throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.scrollToViewElement(this.monthlyPay);
		eleUtil.waitForElementVisible(this.monthlyPay, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		String monthlyPayValue=driver.findElement(By.id("monthly_pay")).getAttribute("value");
		System.out.println("getting Montlypay="+monthlyPayValue);
		return monthlyPayValue;
	}
	@Step("...change Basic in earnings...")
	public String getBasicVlue() throws InterruptedException {
		//eleUtil.waitForElementVisible(this.basic, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		System.out.println("gross total in get basic value="+gettingGrossTotal());
		Double valOfBasic=Double.parseDouble(firstBasicVal());
		Double grossTotal=Double.parseDouble(gettingGrossTotal());
		Double montlyPay=Double.parseDouble(gettingMonthlyPay());
		Double basicSal=(montlyPay-grossTotal)+(valOfBasic);
		String basic=Double.toString(basicSal);
		System.out.println("getting basic="+basic);
		return basic;
		//eleUtil.doSendKeys(this.basic, basic);
	}
	@Step("...click on save button...")
	public void clickonSave() {
		eleUtil.scrollToViewElement(saveButton);
		eleUtil.doClick(saveButton);
	}
	@Step("... is msg displayed after create payroll....")
	public boolean isMessageDisplayedAfterPyRoll() throws InterruptedException {
		Thread.sleep(3000);
		try {
		return eleUtil.getElement(this.sucessmsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}
		
	}
	@Step("...click on ok button...")
	public void clickonOk() {
		eleUtil.doClick(okButton);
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
	@Step("...click on view button...")
	public void clickOnView() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(viewButton);
	}
	@Step("...get Basic amount....")
	public String getBasicAmount() throws InterruptedException {
		Thread.sleep(3000);
		String basicAmount=driver.findElement(By.id("Basic")).getAttribute("value");
		basicAmount=basicAmount.replace(",", "");
		return basicAmount;
	}
	@Step("...get PF amount....")
	public String getPFAmount() throws InterruptedException {
		Thread.sleep(3000);
		String PFAmount=driver.findElement(By.id("PF")).getAttribute("value");
		PFAmount=PFAmount.replace(",", "");
		return PFAmount;
	}
	@Step("...get DEDUCTIONS amount....")
	public String getDecuctionAmount() throws InterruptedException {
		Thread.sleep(3000);
		String deductionAmount=driver.findElement(By.id("DEDUCTIONS")).getAttribute("value");
		deductionAmount=deductionAmount.replace(",", "");
		return deductionAmount;
	}
	@Step("...get GROSS_TOTAL amount....")
	public String getGrossTotal() throws InterruptedException {
		Thread.sleep(3000);
		String grossTotal=driver.findElement(By.id("GROSS_TOTAL")).getAttribute("value");
		grossTotal=grossTotal.replace(",", "");
		return grossTotal;
	}
	@Step("...get NET_PAY amount....")
	public String getNetPay() throws InterruptedException {
		Thread.sleep(3000);
		String netPay=driver.findElement(By.id("NET_PAY")).getAttribute("value");
		netPay=netPay.replace(",", "");
		return netPay;
	}
	@Step("...get NET_PAY amount....")
	public String getTaxAmount() throws InterruptedException {
		Thread.sleep(3000);
		String netPay=driver.findElement(By.id("Tax")).getAttribute("value");
		netPay=netPay.replace(",", "");
		return netPay;
	}
	@Step("....get text with column name...")
	public String getColumnText(String columnName) {
		String amount=driver.findElement(By.id(columnName)).getAttribute("value");//Tax
		amount=amount.replace(",", "");
		//amount=amount.replace(".", "");
		return amount;
	}
}
