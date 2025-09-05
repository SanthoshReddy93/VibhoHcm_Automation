package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEmployeePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By employeeManagementTab = By.xpath("//a[contains(text(),'Employee Management')]");
	private By employeeAnnualPerformanceTab =By.xpath("//a[contains(text(),'Employee Annual Performance')]");
	private By employeeChecksTab =By.xpath("//a[contains(text(),'Employee Checks')]");
	private By employeeDocumentsTab =By.xpath("//a[contains(text(),'Employee Documents')]");
	private By employeePayrollDetailsTab =By.xpath("//a[contains(text(),'Employee Payroll Details')]");
	private By letterOfServiceTab =By.xpath("//a[contains(text(),'Letter of service')]");

	//2. Create a page constructor
	public AdminEmployeePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	@Step("...getting Admin Employee page url...")
	public String getAdminEmployeePageUrl() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_EMPLOYEE_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Employee Page URL: "+url);
		return url;
	}
	
	@Step("...click on Admin Employee Management Tab page...")
	public AdminEmployeeManagementPage clickOnEmployeeManagementTab() {
		eleUtil.waitForElementVisible(employeeManagementTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.employeeManagementTab);
		return new AdminEmployeeManagementPage(driver);
		
	}
	
	@Step("...click on Admin Employee Annual Performance Tab page...")
	public AdminEmployeeAnnualPerformancePage clickOnEmployeeAnnualPerformanceTab() {
		eleUtil.waitForElementVisible(this.employeeAnnualPerformanceTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		return new AdminEmployeeAnnualPerformancePage(driver);
	}
	
	@Step("...click on Admin Employee Checks Tab page...")
	public AdminEmployeeChecksPage clickOnEmployeeChecksTab() {
		eleUtil.waitForElementVisible(this.employeeChecksTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		return new AdminEmployeeChecksPage(driver);
	}
	
	@Step("...click on Admin Employee Documents Tab page...")
	public AdminEmployeeDocumentsPage clickOnEmployeeDocumentsTab() {
		eleUtil.waitForElementVisible(this.employeeDocumentsTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		return new AdminEmployeeDocumentsPage(driver);
	}


}
