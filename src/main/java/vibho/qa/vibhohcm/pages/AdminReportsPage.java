package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReportsPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

	//leaves
	private By leaveAvailed=By.xpath("//a[contains(text(),'Leave Availed ')]");
	private By leaveBalances=By.xpath("//a[text()='Leave Balances']");
	private By leaveClosingBalanceReport=By.xpath("//a[text()='Leave Closing Balance']");
	private By leaveAvailedAndBalance=By.xpath("//a[text()='Leave Availed and Balance']");

	//recruitment
	private By company =By.xpath("//a[text()='Company']");
	private By jobs = By.xpath("//a[text()='Jobs']");
	private By jobStatus = By.xpath("//a[text()='Jobs Status']");

	//
	private By claimsReports= By.xpath("//a[text()='Claims Reports']");

	//attendance
	private By attendanceAbsent=By.xpath("//a[text()='Attendance Absent']");
	private By attendanceRegularization=By.xpath("//a[text()='Attendance Regularization']");
	private By attendanceSummary=By.xpath("//a[text()='Attendance Summary']");
	private By attendanceMuster=By.xpath("//a[text()='Attendance Muster']");

	//payroll
	private By EmployeeCTCDetails=By.xpath("//a[text()='Employee CTC Details']");
	private By EPFSummary=By.xpath("//a[text()='EPF Summary']");
	private By PaySummary=By.xpath("//a[text()='Employee Pay Summary']");
	private By EmployeeMonthlySalaryStatement=By.xpath("//a[text()='Employee Monthly Salary Statement']");
	private By PTSummary=By.xpath("//a[text()='PT Summary']");
	private By PTMonthlyStatement=By.xpath("//a[text()='PT Monthly Statement']");


	//2. Create a page constructor
	public AdminReportsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//////..........leaves....................

	@Step("...click on  leaveAvailed Tab ...")
	public AdminReportsLeaveAvailedPage clickOnLeaveAvailedTab() {
		eleUtil.waitForElementVisible(leaveAvailed, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.leaveAvailed);
		return new AdminReportsLeaveAvailedPage(driver);

	}
	@Step("...click on  leaveBalances Tab ...")
	public AdminReportsLeaveBalancesPage clickOnLeaveBalancesTab() {
		eleUtil.waitForElementVisible(leaveBalances, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.leaveBalances);
		return new AdminReportsLeaveBalancesPage(driver);

	}
	@Step("...click on  leave closing Balance Tab ...")
	public AdminReportsLeaveClosingBalancePage clickOnLeaveClosingBalanceTab() {
		eleUtil.waitForElementVisible(leaveClosingBalanceReport, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.leaveClosingBalanceReport);
		return new AdminReportsLeaveClosingBalancePage(driver);

	}
	@Step("...click on  leaves availe and balance  Tab ...")
	public AdminReportsLeaveAvailedAndBalancePage clickOnLeaveAvailedAndBalanceTab() {
		eleUtil.waitForElementVisible(leaveAvailedAndBalance, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.leaveAvailedAndBalance);
		return new AdminReportsLeaveAvailedAndBalancePage(driver);

	}
	//////////.........Recruitment.....................
	
	@Step("...click on  company Tab ...")
	public AdminReportsCompanyPage clickOnCompanyTab() {
		eleUtil.waitForElementVisible(company, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.company);
		return new AdminReportsCompanyPage(driver);

	}
	@Step("...click on  Jobs Tab ...")
	public AdminReportsJobsPage clickOnJobsTab() {
		eleUtil.waitForElementVisible(jobs, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.jobs);
		return new AdminReportsJobsPage(driver);

	}
	@Step("...click on  Job status Tab ...")
	public AdminReportsJobStatusPage clickOnJobStatusTab() {
		eleUtil.waitForElementVisible(jobStatus, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.jobStatus);
		return new AdminReportsJobStatusPage(driver);

	}
	//.......claims.................
	@Step("...click on  claimes reports Tab ...")
	public AdminReportsClaimsReportsPage clickOnClaimsReportsTab() {
		eleUtil.waitForElementVisible(claimsReports, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.claimsReports);
		return new AdminReportsClaimsReportsPage(driver);

	}
	//.............. Attendance...........
	@Step("...click on  attendance absent reports Tab ...")
	public AdminReportsAttendanceAbsentPage clickOnAttendanceAbsentReportsTab() {
		eleUtil.waitForElementVisible(attendanceAbsent, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.attendanceAbsent);
		return new AdminReportsAttendanceAbsentPage(driver);

	}
	@Step("...click on  attendance absent reports Tab ...")
	public AdminReportsAttendanceRegularizationPage clickOnAttendanceRegularizationReportsTab() {
		eleUtil.waitForElementVisible(attendanceRegularization, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.attendanceRegularization);
		return new AdminReportsAttendanceRegularizationPage(driver);

	}
	@Step("...click on  attendance summery reports Tab ...")
	public AdminReportsAttendanceSummeryPage clickOnAttendanceSummeryTab() {
		eleUtil.waitForElementVisible(attendanceSummary, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.attendanceSummary);
		return new AdminReportsAttendanceSummeryPage(driver);

	}
	@Step("...click on  attendance summery reports Tab ...")
	public AdminReportsAttendanceMusterPage clickOnAttendanceMusterTab() {
		eleUtil.waitForElementVisible(attendanceMuster, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.attendanceMuster);
		return new AdminReportsAttendanceMusterPage(driver);

	}

	//.................payroll.............
	@Step("...click on  employee ctc details reports Tab ...")
	public AdminReportsEmployeeCTCDetailsPage clickOnEmployeeCTCDatailsTab() {
		eleUtil.waitForElementVisible(EmployeeCTCDetails, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.EmployeeCTCDetails);
		return new AdminReportsEmployeeCTCDetailsPage(driver);

	}
	@Step("...click on  employee EPF summary details reports Tab ...")
	public AdminReportsEPFSummaryPage clickOnEPFSummaryTab() {
		eleUtil.waitForElementVisible(EPFSummary, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.EPFSummary);
		return new AdminReportsEPFSummaryPage(driver);

	}
	@Step("...click on  employee PaySummary details reports Tab ...")
	public AdminReportsPaySummaryPage clickOnPaySummaryTab() {
		eleUtil.waitForElementVisible(PaySummary, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.PaySummary);
		return new AdminReportsPaySummaryPage(driver);

	}
	@Step("...click on  employee PaySummary details reports Tab ...")
	public AdminReportsEmployeeMonthlySalaryStatementPage clickOnEmployeeMonthlySalaryStatementTab() {
		eleUtil.waitForElementVisible(EmployeeMonthlySalaryStatement, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.EmployeeMonthlySalaryStatement);
		return new AdminReportsEmployeeMonthlySalaryStatementPage(driver);

	}
	@Step("...click on  PT Summary reports Tab ...")
	public AdminReportsPTSummaryPage clickOnPTSummaryTab() {
		eleUtil.waitForElementVisible(PTSummary, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.PTSummary);
		return new AdminReportsPTSummaryPage(driver);

	}
	@Step("...click on  P TMonthly Statement reports Tab ...")
	public AdminReportsPTMonthlyStatementPage clickOnPTMonthlyStatementTab() {
		eleUtil.waitForElementVisible(PTMonthlyStatement, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.scrollToViewElement(PTMonthlyStatement);
		eleUtil.doActionsClick(this.PTMonthlyStatement);
		return new AdminReportsPTMonthlyStatementPage(driver);

	}
}
