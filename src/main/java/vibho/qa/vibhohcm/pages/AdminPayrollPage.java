package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminPayrollPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By payRunsTab=By.xpath("//a[contains(text(),'Pay Runs')]");
	private By earningsAndDeductionsTab=By.xpath("//a[contains(text(),'Earnings and Deductions')]");
	private By employeePayrollDetailsTab=By.xpath("//a[contains(text(),'Employee Payroll Details')]");
	private By payslipTab=By.xpath("//a[contains(text(),'Payslip')]");


	//2. Create a page constructor
	public AdminPayrollPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line

	}

	//3. Create page actions/Methods
	@Step("...clicking on admin Pay Runs Tab...")
	public AdminPayRunsPage clickPayRunsTab() {
		eleUtil.waitForElementPresence(payRunsTab, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(payRunsTab);
		return new AdminPayRunsPage(driver);
	}
	
	@Step("...clicking on admin Earnings And Deductions Tab...")
	public AdminEarningsAndDeductionsPage clickEarningsAndDeductionsTab() {
		eleUtil.waitForElementPresence(earningsAndDeductionsTab, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(earningsAndDeductionsTab);
		return new AdminEarningsAndDeductionsPage(driver);
	}
	
	@Step("...clicking on admin employee Payroll Details Tab...")
	public AdminEmployeePayrollDetailsPage clickEmployeePayrollDetailsTab() {
		eleUtil.waitForElementPresence(employeePayrollDetailsTab, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(employeePayrollDetailsTab);
		return new AdminEmployeePayrollDetailsPage(driver);
	}
	
	
	@Step("...clicking on admin payslip Tab...")
	public AdminPaySlipPage clickPayslipTab() {
		eleUtil.waitForElementPresence(payslipTab, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(payslipTab);
		return new AdminPaySlipPage(driver);
	}
}
